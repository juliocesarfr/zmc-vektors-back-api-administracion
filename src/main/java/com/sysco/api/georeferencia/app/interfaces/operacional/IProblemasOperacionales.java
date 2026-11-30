package com.sysco.api.georeferencia.app.interfaces.operacional;

import com.sysco.api.georeferencia.app.dto.operacional.FiltroProblemasOperacionalesRequest;
import com.sysco.api.georeferencia.app.dto.operacional.OpcionFiltroOperacional;
import com.sysco.api.georeferencia.app.dto.operacional.ProblemaOperacionalMapa;

import java.util.List;

public interface IProblemasOperacionales {

    List<ProblemaOperacionalMapa> listarProblemasOperacionales(FiltroProblemasOperacionalesRequest filtro);

    List<OpcionFiltroOperacional> listarFiltros();
}
