// SucursalRepositoryImpl.java
package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Sucursal;
import com.accenture.franquicias.domain.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SucursalRepositoryImpl implements SucursalRepository {

    private final R2dbcSucursalRepository r2dbcRepo;

    @Override
    public Mono<Sucursal> save(Sucursal sucursal) {
        return r2dbcRepo.save(sucursal);
    }

    @Override
    public Mono<Sucursal> findById(String id) {
        return r2dbcRepo.findById(id);
    }

    @Override
    public Flux<Sucursal> findByFranquiciaId(String franquiciaId) {
        return r2dbcRepo.findByFranquiciaId(franquiciaId);
    }

    @Override
    public Mono<Sucursal> update(Sucursal sucursal) {
        return r2dbcRepo.save(sucursal);
    }
}