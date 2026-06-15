// FranquiciaRepositoryImpl.java
package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Franquicia;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FranquiciaRepositoryImpl implements FranquiciaRepository {

    private final R2dbcFranquiciaRepository r2dbcRepo;

    @Override
    public Mono<Franquicia> save(Franquicia franquicia) {
        return r2dbcRepo.save(franquicia);
    }

    @Override
    public Mono<Franquicia> findById(String id) {
        return r2dbcRepo.findById(id);
    }

    @Override
    public Flux<Franquicia> findAll() {
        return r2dbcRepo.findAll();
    }

    @Override
    public Mono<Franquicia> update(Franquicia franquicia) {
        return r2dbcRepo.save(franquicia); // save hace upsert: insert si no tiene id, update si tiene
    }
}