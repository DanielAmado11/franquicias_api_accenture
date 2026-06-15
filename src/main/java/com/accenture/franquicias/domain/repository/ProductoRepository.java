package com.accenture.franquicias.domain.repository;

import com.accenture.franquicias.domain.model.Producto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductoRepository {
    Mono<Producto> save(Producto producto);

    Mono<Producto> findById(String id);

    Flux<Producto> findBySucursalId(String sucursalId);

    Mono<Void> deleteById(String id);

    Mono<Producto> update(Producto producto);

    Mono<Producto> findTopStockBySucursalId(String sucursalId);
}