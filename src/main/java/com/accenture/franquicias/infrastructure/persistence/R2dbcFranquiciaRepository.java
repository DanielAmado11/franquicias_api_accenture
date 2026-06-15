package com.accenture.franquicias.infrastructure.persistence;

import com.accenture.franquicias.domain.model.Franquicia;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface R2dbcFranquiciaRepository
        extends ReactiveCrudRepository<Franquicia, String> {
}