package com.sysco.api.georeferencia.app.servicios;

import com.sysco.api.georeferencia.app.dto.operacional.FiltroProblemasOperacionalesRequest;
import com.sysco.api.georeferencia.app.dto.operacional.OpcionFiltroOperacional;
import com.sysco.api.georeferencia.app.dto.operacional.ProblemaOperacionalMapa;
import com.sysco.api.georeferencia.app.repositorio.ProblemasOperacionalesRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
public class ProblemasOperacionalesService {

    @Autowired
    private ProblemasOperacionalesRepositorio repo;

    public Mono<List<ProblemaOperacionalMapa>> listarProblemasOperacionales(FiltroProblemasOperacionalesRequest filtro) {
        return Mono.fromCallable(() -> this.repo.listarProblemasOperacionales(filtro))
                .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<List<OpcionFiltroOperacional>> listarFiltros() {
        return Mono.fromCallable(() -> this.repo.listarFiltros())
                .subscribeOn(Schedulers.boundedElastic());
    }
}
