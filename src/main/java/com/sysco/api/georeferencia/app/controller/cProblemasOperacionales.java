package com.sysco.api.georeferencia.app.controller;

import com.sysco.api.georeferencia.app.dto.operacional.FiltroProblemasOperacionalesRequest;
import com.sysco.api.georeferencia.app.dto.operacional.OpcionFiltroOperacional;
import com.sysco.api.georeferencia.app.dto.operacional.ProblemaOperacionalMapa;
import com.sysco.api.georeferencia.app.excepciones.GenericoExcepcion;
import com.sysco.api.georeferencia.app.seguridad.tokens_webflux;
import com.sysco.api.georeferencia.app.servicios.ProblemasOperacionalesService;
import com.zmc.sysco.master.clases.models.genericos.response_generic;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/vektors-operacional")
@RequiredArgsConstructor
public class cProblemasOperacionales {
    private final tokens_webflux tokenFunction;
    private final ProblemasOperacionalesService service;

    // El token solo se valida: los datos salen de la base del GIS de la EPS donde corre el backend.
    @PostMapping("/problemas/listar")
    public Mono<ResponseEntity<response_generic<List<ProblemaOperacionalMapa>>>> listarProblemasOperacionales(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION) String authHeader,
            @RequestBody FiltroProblemasOperacionalesRequest filtro
    ) {
        return this.tokenFunction.DecodeToken(authHeader)
                .flatMap(userLogin -> this.service.listarProblemasOperacionales(filtro))
                .flatMap(GenericoExcepcion::success)
                .doOnSuccess(response -> log.info("Operación exitosa: Problemas operacionales obtenidos"))
                .doOnError(error -> log.error("Error en Operación: {}", error.getMessage()))
                .onErrorResume(GenericoExcepcion::error);
    }

    // Listas de los filtros (localidades y tipos de problema), para elegirlos antes de buscar.
    @GetMapping("/problemas/filtros")
    public Mono<ResponseEntity<response_generic<List<OpcionFiltroOperacional>>>> listarFiltros(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION) String authHeader
    ) {
        return this.tokenFunction.DecodeToken(authHeader)
                .flatMap(userLogin -> this.service.listarFiltros())
                .flatMap(GenericoExcepcion::success)
                .doOnSuccess(response -> log.info("Operación exitosa: filtros de problemas operacionales obtenidos"))
                .doOnError(error -> log.error("Error en Operación: {}", error.getMessage()))
                .onErrorResume(GenericoExcepcion::error);
    }
}
