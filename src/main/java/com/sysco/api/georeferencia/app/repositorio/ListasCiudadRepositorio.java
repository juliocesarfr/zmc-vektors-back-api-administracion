package com.sysco.api.georeferencia.app.repositorio;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.sysco.api.georeferencia.app.config.IGenericRepo;
import com.sysco.api.georeferencia.app.excepciones.RepositorioExcepcion;
import com.zmc.sysco.master.clases.dto.validar_login;

/**
 * Sucursales y sectores por ciclo leídos de la base comercial del sistema elegido al entrar (la de otra ciudad, como
 * Requena, si el sistema apunta a ella). Mismos procedimientos que la API externa, que siempre lee la base del config.xml.
 */
@Repository
public class ListasCiudadRepositorio extends IGenericRepo {

    public List<Map<String, Object>> sucursalesPorCiclo(String codciclo, validar_login usuario) {
        try {
            return this.jTemplateSIINCO(usuario).queryForList("exec dbo.usp_sysco_sucursales_x_ciclo ?,?",
                    usuario.getCodempdefault(), codciclo);
        } catch (Exception error) {
            throw new RepositorioExcepcion(error.getMessage());
        }
    }

    public List<Map<String, Object>> sectoresPorCiclo(String codsuc, String codciclo, validar_login usuario) {
        try {
            return this.jTemplateSIINCO(usuario).queryForList("exec usp_sysco_sectores_x_ciclo ?,?,?",
                    usuario.getCodempdefault(), codsuc, codciclo);
        } catch (Exception error) {
            throw new RepositorioExcepcion(error.getMessage());
        }
    }
}
