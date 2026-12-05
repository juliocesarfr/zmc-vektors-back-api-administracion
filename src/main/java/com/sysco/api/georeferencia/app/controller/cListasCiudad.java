package com.sysco.api.georeferencia.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sysco.api.georeferencia.app.excepciones.GenericoExcepcion;
import com.sysco.api.georeferencia.app.repositorio.ListasCiudadRepositorio;
import com.sysco.api.georeferencia.app.seguridad.tokens_webflux;
import com.zmc.sysco.master.clases.models.genericos.response_generic;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

/** Listas de las pantallas de Vektors que deben salir de la base comercial del sistema elegido (por ejemplo Requena). */
@RestController
@RequestMapping("/vektors-listas")
public class cListasCiudad {
    private final tokens_webflux tokenFunction;
    private final ListasCiudadRepositorio repositorio;

    public cListasCiudad(tokens_webflux tokenFunction, ListasCiudadRepositorio repositorio) {
        this.tokenFunction = tokenFunction;
        this.repositorio = repositorio;
    }

    @GetMapping("/sucursales-x-ciclo/{codciclo}")
    public Mono<ResponseEntity<response_generic<List<Map<String, Object>>>>> sucursalesPorCiclo(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION) String authHeader, @PathVariable String codciclo) {
        return this.tokenFunction.DecodeToken(authHeader)
                .flatMap(usuario -> Mono.fromCallable(() -> this.repositorio.sucursalesPorCiclo(codciclo, usuario))
                        .subscribeOn(Schedulers.boundedElastic()))
                .flatMap(GenericoExcepcion::success)
                .onErrorResume(GenericoExcepcion::error);
    }

    @GetMapping("/sectores-x-ciclo/{codsuc}/{codciclo}")
    public Mono<ResponseEntity<response_generic<List<Map<String, Object>>>>> sectoresPorCiclo(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION) String authHeader,
            @PathVariable String codsuc, @PathVariable String codciclo) {
        return this.tokenFunction.DecodeToken(authHeader)
                .flatMap(usuario -> Mono.fromCallable(() -> this.repositorio.sectoresPorCiclo(codsuc, codciclo, usuario))
                        .subscribeOn(Schedulers.boundedElastic()))
                .flatMap(GenericoExcepcion::success)
                .onErrorResume(GenericoExcepcion::error);
    }
}
