package com.sysco.api.georeferencia.app.repositorio;

import com.sysco.api.georeferencia.app.config.IGenericRepo;
import com.sysco.api.georeferencia.app.dto.operacional.FiltroProblemasOperacionalesRequest;
import com.sysco.api.georeferencia.app.dto.operacional.OpcionFiltroOperacional;
import com.sysco.api.georeferencia.app.dto.operacional.ProblemaOperacionalMapa;
import com.sysco.api.georeferencia.app.excepciones.RepositorioExcepcion;
import com.sysco.api.georeferencia.app.interfaces.operacional.IProblemasOperacionales;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

// Los problemas operacionales están en la base del GIS (PostgreSQL de EMAPA), no en la base comercial:
// la función ya trae la coordenada (del cliente o de la solicitud).
@Repository
public class ProblemasOperacionalesRepositorio extends IGenericRepo implements IProblemasOperacionales {

    @Override
    public List<ProblemaOperacionalMapa> listarProblemasOperacionales(FiltroProblemasOperacionalesRequest filtro) {
        try {
            String query = "select * from public.fn_vektors_problemas_operacionales(?, ?, ?, ?, ?, ?, ?)";
            return this.jTemplateGIS().query(query,
                    new BeanPropertyRowMapper<>(ProblemaOperacionalMapa.class),
                    Timestamp.valueOf(filtro.getFechaini()),
                    Timestamp.valueOf(filtro.getFechafin()),
                    filtro.getCodsuc() == null || filtro.getCodsuc().isBlank() ? "%" : filtro.getCodsuc(),
                    filtro.getCodcliente() == null ? 0L : filtro.getCodcliente(),
                    vacioComo(filtro.getUbigeo(), "%"),
                    vacioComo(filtro.getAlcance(), "%"),
                    vacioComo(filtro.getProblemas(), ""));
        } catch (Exception ex) {
            throw new RepositorioExcepcion(ex.getMessage(), ex);
        }
    }

    @Override
    public List<OpcionFiltroOperacional> listarFiltros() {
        try {
            return this.jTemplateGIS().query("select * from public.fn_vektors_problemas_operacionales_filtros()",
                    new BeanPropertyRowMapper<>(OpcionFiltroOperacional.class));
        } catch (Exception ex) {
            throw new RepositorioExcepcion(ex.getMessage(), ex);
        }
    }

    private static String vacioComo(String valor, String todos) {
        return valor == null || valor.isBlank() ? todos : valor;
    }
}
