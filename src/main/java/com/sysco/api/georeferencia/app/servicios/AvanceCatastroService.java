package com.sysco.api.georeferencia.app.servicios;

import com.sysco.api.georeferencia.app.dto.catastro.ClienteAvanceCatastroMapa;
import com.sysco.api.georeferencia.app.dto.catastro.FiltroAvanceCatastroRequest;
import com.sysco.api.georeferencia.app.repositorio.AvanceCatastroRepositorio;
import com.zmc.sysco.master.clases.dto.validar_login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
public class AvanceCatastroService {

    @Autowired
    private AvanceCatastroRepositorio repo;

    public Mono<List<ClienteAvanceCatastroMapa>> listarAvanceCatastro(FiltroAvanceCatastroRequest filtro, validar_login userLogin) {
        return Mono.fromCallable(() -> this.repo.listarAvanceCatastro(filtro, userLogin))
                .subscribeOn(Schedulers.boundedElastic());
    }
}
