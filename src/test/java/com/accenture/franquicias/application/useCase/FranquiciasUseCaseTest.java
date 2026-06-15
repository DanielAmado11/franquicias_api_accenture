package com.accenture.franquicias.application.usecase;

import com.accenture.franquicias.domain.model.Franquicia;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranquiciaUseCaseTest {

    @Mock
    private FranquiciaRepository franquiciaRepository;

    @InjectMocks
    private FranquiciaUseCase franquiciaUseCase;

    @Test
    void crearFranquicia_debeRetornarFranquiciaGuardada() {
        Franquicia input = Franquicia.builder().nombre("McDonalds").build();
        Franquicia saved = Franquicia.builder().id("1").nombre("McDonalds").build();

        when(franquiciaRepository.save(any(Franquicia.class)))
            .thenReturn(Mono.just(saved));

        StepVerifier.create(franquiciaUseCase.crearFranquicia(input))
            .expectNextMatches(f ->
                f.getId().equals("1") &&
                f.getNombre().equals("McDonalds")
            )
            .verifyComplete();
    }

    @Test
    void obtenerFranquicia_cuandoExiste_debeRetornarFranquicia() {
        Franquicia franquicia = Franquicia.builder().id("1").nombre("McDonalds").build();

        when(franquiciaRepository.findById("1"))
            .thenReturn(Mono.just(franquicia));

        StepVerifier.create(franquiciaUseCase.obtenerFranquiciaPorId("1"))
            .expectNextMatches(f -> f.getNombre().equals("McDonalds"))
            .verifyComplete();
    }

    @Test
    void obtenerFranquicia_cuandoNoExiste_debeRetornarError() {
        when(franquiciaRepository.findById("99"))
            .thenReturn(Mono.empty());

        StepVerifier.create(franquiciaUseCase.obtenerFranquiciaPorId("99"))
            .expectErrorMatches(error ->
                error instanceof RuntimeException &&
                error.getMessage().contains("Franquicia no encontrada")
            )
            .verify();
    }

    @Test
    void obtenerTodas_debeRetornarListaDeFranquicias() {
        Franquicia f1 = Franquicia.builder().id("1").nombre("McDonalds").build();
        Franquicia f2 = Franquicia.builder().id("2").nombre("Subway").build();

        when(franquiciaRepository.findAll())
            .thenReturn(Flux.just(f1, f2));

        StepVerifier.create(franquiciaUseCase.obtenerTodasFranquicias())
            .expectNextMatches(f -> f.getNombre().equals("McDonalds"))
            .expectNextMatches(f -> f.getNombre().equals("Subway"))
            .verifyComplete();
    }

    @Test
    void actualizarNombre_cuandoExiste_debeActualizarNombre() {
        Franquicia existente = Franquicia.builder().id("1").nombre("McDonalds").build();
        Franquicia actualizada = Franquicia.builder().id("1").nombre("McDonald's Corp").build();

        when(franquiciaRepository.findById("1")).thenReturn(Mono.just(existente));
        when(franquiciaRepository.update(any(Franquicia.class))).thenReturn(Mono.just(actualizada));

        StepVerifier.create(franquiciaUseCase.actualizarNombre("1", "McDonald's Corp"))
            .expectNextMatches(f -> f.getNombre().equals("McDonald's Corp"))
            .verifyComplete();
    }
}