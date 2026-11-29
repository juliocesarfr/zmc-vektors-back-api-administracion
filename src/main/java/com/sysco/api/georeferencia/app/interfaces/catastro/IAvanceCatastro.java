package com.sysco.api.georeferencia.app.interfaces.catastro;

import com.sysco.api.georeferencia.app.dto.catastro.ClienteAvanceCatastroMapa;
import com.sysco.api.georeferencia.app.dto.catastro.FiltroAvanceCatastroRequest;
import com.zmc.sysco.master.clases.dto.validar_login;

import java.util.List;

public interface IAvanceCatastro {

    List<ClienteAvanceCatastroMapa> listarAvanceCatastro(FiltroAvanceCatastroRequest filtro, validar_login userLogin);
}
