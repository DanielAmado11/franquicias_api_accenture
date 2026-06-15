package com.accenture.franquicias.presentation.controller;

import com.accenture.franquicias.application.usecase.FranquiciaUseCase;
import com.accenture.franquicias.domain.model.Franquicia;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import lombok.extern.slf4j.Slf4j;
@RestController
@RequestMapping("/api/franquicias")
@RequiredArgsConstructor
@Slf4j
public class FranquiciaController {

    private final FranquiciaUseCase franquiciaUseCase;

    // POST /api/franquicias
    @PostMapping
    public Mono<Franquicia> crearFranquicia(@RequestBody Franquicia franquicia) {
        log.info("Creando franquicia: {}", franquicia);
        return franquiciaUseCase.crearFranquicia(franquicia);
    }

    // GET /api/franquicias
    @GetMapping
    public Flux<Franquicia> obtenerTodasFranquicias() {
        return franquiciaUseCase.obtenerTodasFranquicias();
    }

    // GET /api/franquicias/{id}
    @GetMapping("/{id}")
    public Mono<Franquicia> obtenerFranquiciaPorId(@PathVariable String id) {
        return franquiciaUseCase.obtenerFranquiciaPorId(id);
    }

    // PATCH /api/franquicias/{id}/nombre
    @PatchMapping("/{id}/nombre")
    public Mono<Franquicia> actualizarNombreFranquicia(@PathVariable String id,
            @RequestBody Franquicia franquicia) {
        return franquiciaUseCase.actualizarNombre(id, franquicia.getNombre());
    }

}