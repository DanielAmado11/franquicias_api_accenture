package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Sucursal;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface R2dbcSucursalRepository
        extends ReactiveCrudRepository<Sucursal, String> {
    Flux<Sucursal> findByFranquiciaId(String franquiciaId);
}