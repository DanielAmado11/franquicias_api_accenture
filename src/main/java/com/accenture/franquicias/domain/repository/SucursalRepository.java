package com.accenture.franquicias.domain.repository;

import com.accenture.franquicias.domain.model.Sucursal;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SucursalRepository {
    Mono<Sucursal> save(Sucursal sucursal);

    Mono<Sucursal> findById(String id);

    Flux<Sucursal> findByFranquiciaId(String franquiciaId);

    Mono<Sucursal> update(Sucursal sucursal);
}