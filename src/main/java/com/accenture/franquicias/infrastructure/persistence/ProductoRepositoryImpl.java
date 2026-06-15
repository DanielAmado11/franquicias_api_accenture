package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Producto;
import com.accenture.franquicias.domain.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductoRepositoryImpl implements ProductoRepository {

    private final R2dbcProductoRepository r2dbcRepo;

    @Override
    public Mono<Producto> save(Producto producto) {
        return r2dbcRepo.save(producto);
    }

    @Override
    public Mono<Producto> findById(String id) {
        return r2dbcRepo.findById(id);
    }

    @Override
    public Flux<Producto> findBySucursalId(String sucursalId) {
        return r2dbcRepo.findBySucursalId(sucursalId);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return r2dbcRepo.deleteById(id);
    }

    @Override
    public Mono<Producto> update(Producto producto) {
        return r2dbcRepo.save(producto);
    }

    @Override
    public Mono<Producto> findTopStockBySucursalId(String sucursalId) {
        return r2dbcRepo.findTopStockBySucursalId(sucursalId);
    }
}