package com.sysco.api.georeferencia.app.database;


import java.io.IOException;

import javax.sql.DataSource;
import javax.xml.parsers.ParserConfigurationException;

import com.sysco.api.georeferencia.app.config.ConfigXML;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.xml.sax.SAXException;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import com.zmc.sysco.master.clases.dto.validar_login;

@Configuration
public class DataBaseConfig {
    @Autowired
    private ConfigXML conf;

    public DataSource masterDataSource(validar_login u) throws SAXException, IOException, ParserConfigurationException {
        String cadena_conexion = "jdbc:jtds:sybase://" + u.getIpservidor() + ":" + u.getPuerto() + "/" + u.getNombre_bd();

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(conf.obtiene_parametros().getClas());
        ds.setUrl(cadena_conexion);
        ds.setUsername(u.getCodusu());
        ds.setPassword(u.getPassword());

        return ds;
    }

    // Base comercial: la del config.xml. Si el sistema elegido al entrar apunta a otro servidor (otra ciudad de la
    // misma EPS con su propia base comercial, por ejemplo VEKTORS REQUENA), se usa el servidor y la base de ese sistema.
    public DataSource masterDataSourceSIINCO(validar_login u) throws SAXException, IOException, ParserConfigurationException {
        String ipServidor = String.valueOf(conf.obtiene_parametros().getIpservidorbd()).trim();
        String puerto = String.valueOf(conf.obtiene_parametros().getPuertobd()).trim();
        String nombreBase = String.valueOf(conf.obtiene_parametros().getNombrebdcomercial()).trim();
        boolean esOtroServidor = u.getIpservidor() != null && !u.getIpservidor().isBlank()
                && !u.getIpservidor().trim().equals(ipServidor)
                && u.getNombre_bd() != null && !u.getNombre_bd().isBlank();
        if (esOtroServidor) {
            ipServidor = u.getIpservidor().trim();
            nombreBase = u.getNombre_bd().trim();
            if (u.getPuerto() != null && !u.getPuerto().isBlank()) puerto = u.getPuerto().trim();
        }
        // Las consultas al GIS que siguen en este mismo hilo buscan las fichas de esa misma ciudad.
        BASE_COMERCIAL_DEL_HILO.set(esOtroServidor ? new BaseComercialDelHilo(nombreBase, System.currentTimeMillis()) : null);
        String cadena_conexion = "jdbc:jtds:sybase://" + ipServidor + ":" + puerto + "/" + nombreBase;
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(conf.obtiene_parametros().getClas());
        ds.setUrl(cadena_conexion);
        ds.setUsername(u.getCodusu());
        ds.setPassword(u.getPassword());

        return ds;
    }

    // Otra ciudad (otra base comercial) con que trabaja la petición en curso. Se renueva en cada consulta a la base
    // comercial y caduca pronto, para que un hilo reutilizado por otra petición no herede la ciudad anterior.
    private record BaseComercialDelHilo(String nombreBase, long momento) {}
    private static final ThreadLocal<BaseComercialDelHilo> BASE_COMERCIAL_DEL_HILO = new ThreadLocal<>();
    private static final long VIGENCIA_BASE_COMERCIAL_MS = 60_000;
    private final java.util.Map<String, HikariDataSource> gisPorBaseComercial = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * Pool del GIS para la petición en curso. Con otra ciudad, cada conexión avisa su base comercial
     * (vektors.base_comercial) y las funciones del GIS buscan las fichas de esa ciudad; si no, es el pool de siempre.
     */
    public DataSource gisDataSourceDeLaPeticion() throws SAXException, IOException, ParserConfigurationException {
        BaseComercialDelHilo base = BASE_COMERCIAL_DEL_HILO.get();
        if (base == null || System.currentTimeMillis() - base.momento() > VIGENCIA_BASE_COMERCIAL_MS
                || !base.nombreBase().matches("[A-Za-z0-9_]+")) {
            return gisDataSource();
        }
        var p = conf.obtiene_parametros();
        return gisPorBaseComercial.computeIfAbsent(base.nombreBase(), nombre -> {
            HikariConfig cfg = new HikariConfig();
            cfg.setJdbcUrl("jdbc:postgresql://" + p.getIpGis() + ":" + p.getPuertoGis() + "/" + p.getNombreBdGis());
            cfg.setUsername(p.getUsuarioGis());
            cfg.setPassword(p.getPasswordGis());
            cfg.setDriverClassName("org.postgresql.Driver");
            cfg.setMaximumPoolSize(3);
            cfg.setMinimumIdle(0);
            cfg.setConnectionTimeout(10000);
            cfg.setConnectionInitSql("select set_config('vektors.base_comercial', '" + nombre + "', false)");
            return new HikariDataSource(cfg);
        });
    }

    private HikariDataSource gisDS;

    public synchronized DataSource gisDataSource()
            throws SAXException, IOException, ParserConfigurationException {
        if (gisDS == null) {
            var p = conf.obtiene_parametros();
            HikariConfig cfg = new HikariConfig();
            cfg.setJdbcUrl("jdbc:postgresql://" + p.getIpGis() + ":"
                    + p.getPuertoGis() + "/" + p.getNombreBdGis());
            cfg.setUsername(p.getUsuarioGis());
            cfg.setPassword(p.getPasswordGis());
            cfg.setDriverClassName("org.postgresql.Driver");
            cfg.setMaximumPoolSize(5);
            cfg.setMinimumIdle(1);
            cfg.setConnectionTimeout(10000);
            gisDS = new HikariDataSource(cfg);
        }
        return gisDS;
    }
}
