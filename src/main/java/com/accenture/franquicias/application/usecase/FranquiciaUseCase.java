package com.accenture.franquicias.application.usecase;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;
import com.accenture.franquicias.domain.model.Franquicia;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class FranquiciaUseCase {
    private final FranquiciaRepository franquiciaRepository;

    public Mono<Franquicia> crearFranquicia(Franquicia franquicia) {
        return franquiciaRepository.save(franquicia);
    }

    public Flux<Franquicia> obtenerTodasFranquicias() {
        return franquiciaRepository.findAll();
    }

    public Mono<Franquicia> obtenerFranquiciaPorId(String id) {
        return franquiciaRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada con id: " + id)));
    }

    public Mono<Franquicia> actualizarNombre(String id, String nuevoNombre) {
        return franquiciaRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada con id: " + id)))
                .flatMap(franquicia -> {
                    franquicia.setNombre(nuevoNombre);
                    return franquiciaRepository.update(franquicia);
                });
    }
}