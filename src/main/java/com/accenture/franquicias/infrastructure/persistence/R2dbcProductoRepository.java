package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Producto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import org.springframework.data.r2dbc.repository.Query;

public interface R2dbcProductoRepository
        extends ReactiveCrudRepository<Producto, String> {

    Flux<Producto> findBySucursalId(String sucursalId);

    @Query("SELECT * FROM producto WHERE sucursal_id = :sucursalId ORDER BY stock DESC LIMIT 1")
    Mono<Producto> findTopStockBySucursalId(String sucursalId);
}