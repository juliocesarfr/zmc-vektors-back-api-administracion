package com.sysco.api.georeferencia.app.controller;

import com.sysco.api.georeferencia.app.dto.catastro.ClienteAvanceCatastroMapa;
import com.sysco.api.georeferencia.app.dto.catastro.FiltroAvanceCatastroRequest;
import com.sysco.api.georeferencia.app.excepciones.GenericoExcepcion;
import com.sysco.api.georeferencia.app.seguridad.tokens_webflux;
import com.sysco.api.georeferencia.app.servicios.AvanceCatastroService;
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
@RequestMapping("/vektors-catastro")
@RequiredArgsConstructor
public class cAvanceCatastro {
    private final tokens_webflux tokenFunction;
    private final AvanceCatastroService service;

    @PostMapping("/avance-catastro/listar")
    public Mono<ResponseEntity<response_generic<List<ClienteAvanceCatastroMapa>>>> listarAvanceCatastro(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION) String authHeader,
            @RequestBody FiltroAvanceCatastroRequest filtro
    ) {
        return this.tokenFunction.DecodeToken(authHeader)
                .flatMap(userLogin -> this.service.listarAvanceCatastro(filtro, userLogin))
                .flatMap(GenericoExcepcion::success)
                .doOnSuccess(response -> log.info("Operación exitosa: Avance del catastro obtenido"))
                .doOnError(error -> log.error("Error en Operación: {}", error.getMessage()))
                .onErrorResume(GenericoExcepcion::error);
    }
}
