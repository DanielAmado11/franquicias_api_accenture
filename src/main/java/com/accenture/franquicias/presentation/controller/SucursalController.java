package com.accenture.franquicias.presentation.controller;

import com.accenture.franquicias.application.usecase.SucursalUseCase;
import com.accenture.franquicias.domain.model.Sucursal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/franquicias")
@RequiredArgsConstructor
public class SucursalController {

    private final SucursalUseCase sucursalUseCase;

    // POST /api/franquicias/{franquiciaId}/sucursales
    @PostMapping("/{franquiciaId}/sucursales")
    // @ResponseStatus(HttpStatus.CREATED)
    public Mono<Sucursal> crear(
            @PathVariable String franquiciaId,
            @RequestBody Sucursal sucursal) {
        return sucursalUseCase.crearSucursal(franquiciaId, sucursal);
    }

    // PATCH /api/franquicias/sucursales/{id}/nombre
    @PatchMapping("/sucursales/{id}/nombre")
    public Mono<Sucursal> actualizarNombre(
            @PathVariable String id,
            @RequestBody Sucursal sucursal) {
        return sucursalUseCase.actualizarNombre(id, sucursal.getNombre());
    }
}