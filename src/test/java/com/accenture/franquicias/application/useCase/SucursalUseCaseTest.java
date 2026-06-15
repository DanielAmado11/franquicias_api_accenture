
package com.accenture.franquicias.application.usecase;

import com.accenture.franquicias.domain.model.Franquicia;
import com.accenture.franquicias.domain.model.Sucursal;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;
import com.accenture.franquicias.domain.repository.SucursalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SucursalUseCaseTest {

    @Mock
    private SucursalRepository sucursalRepository;

    @Mock
    private FranquiciaRepository franquiciaRepository;

    @InjectMocks
    private SucursalUseCase sucursalUseCase;

    @Test
    void crearSucursal_cuandoFranquiciaExiste_debeGuardarSucursal() {
        Franquicia franquicia = Franquicia.builder().id("1").nombre("McDonalds").build();
        Sucursal input = Sucursal.builder().nombre("Sucursal Norte").build();
        Sucursal saved = Sucursal.builder().id("10").nombre("Sucursal Norte").franquiciaId("1").build();

        when(franquiciaRepository.findById("1")).thenReturn(Mono.just(franquicia));
        when(sucursalRepository.save(any(Sucursal.class))).thenReturn(Mono.just(saved));

        StepVerifier.create(sucursalUseCase.crearSucursal("1", input))
            .expectNextMatches(s ->
                s.getId().equals("10") &&
                s.getNombre().equals("Sucursal Norte") &&
                s.getFranquiciaId().equals("1")
            )
            .verifyComplete();
    }

    @Test
    void crearSucursal_cuandoFranquiciaNoExiste_debeRetornarError() {
        when(franquiciaRepository.findById("99")).thenReturn(Mono.empty());

        StepVerifier.create(sucursalUseCase.crearSucursal("99", new Sucursal()))
            .expectErrorMatches(error ->
                error instanceof RuntimeException &&
                error.getMessage().contains("Franquicia no encontrada")
            )
            .verify();
    }

    @Test
    void actualizarNombre_cuandoExiste_debeActualizarNombre() {
        Sucursal existente = Sucursal.builder().id("10").nombre("Sucursal Norte").build();
        Sucursal actualizada = Sucursal.builder().id("10").nombre("Sucursal Sur").build();

        when(sucursalRepository.findById("10")).thenReturn(Mono.just(existente));
        when(sucursalRepository.update(any(Sucursal.class))).thenReturn(Mono.just(actualizada));

        StepVerifier.create(sucursalUseCase.actualizarNombre("10", "Sucursal Sur"))
            .expectNextMatches(s -> s.getNombre().equals("Sucursal Sur"))
            .verifyComplete();
    }

    @Test
    void actualizarNombre_cuandoNoExiste_debeRetornarError() {
        when(sucursalRepository.findById("99")).thenReturn(Mono.empty());

        StepVerifier.create(sucursalUseCase.actualizarNombre("99", "Nuevo Nombre"))
            .expectErrorMatches(error ->
                error instanceof RuntimeException &&
                error.getMessage().contains("Sucursal no encontrada")
            )
            .verify();
    }
}