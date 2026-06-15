// ProductoUseCaseTest.java
package com.accenture.franquicias.application.usecase;

import com.accenture.franquicias.domain.model.Franquicia;
import com.accenture.franquicias.domain.model.Producto;
import com.accenture.franquicias.domain.model.Sucursal;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;
import com.accenture.franquicias.domain.repository.ProductoRepository;
import com.accenture.franquicias.domain.repository.SucursalRepository;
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
class ProductoUseCaseTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private SucursalRepository sucursalRepository;

    @Mock
    private FranquiciaRepository franquiciaRepository;

    @InjectMocks
    private ProductoUseCase productoUseCase;

    @Test
    void agregarProducto_cuandoSucursalExiste_debeGuardarProducto() {
        Sucursal sucursal = Sucursal.builder().id("10").nombre("Sucursal Norte").build();
        Producto input = Producto.builder().nombre("Big Mac").stock(100).build();
        Producto saved = Producto.builder().id("20").nombre("Big Mac").stock(100).sucursalId("10").build();

        when(sucursalRepository.findById("10")).thenReturn(Mono.just(sucursal));
        when(productoRepository.save(any(Producto.class))).thenReturn(Mono.just(saved));

        StepVerifier.create(productoUseCase.agregarProducto("10", input))
            .expectNextMatches(p ->
                p.getId().equals("20") &&
                p.getNombre().equals("Big Mac") &&
                p.getStock() == 100
            )
            .verifyComplete();
    }

    @Test
    void eliminarProducto_cuandoExiste_debeEliminar() {
        Producto producto = Producto.builder().id("20").nombre("Big Mac").build();

        when(productoRepository.findById("20")).thenReturn(Mono.just(producto));
        when(productoRepository.deleteById("20")).thenReturn(Mono.empty());

        StepVerifier.create(productoUseCase.eliminarProducto("20"))
            .verifyComplete();
    }

    @Test
    void eliminarProducto_cuandoNoExiste_debeRetornarError() {
        when(productoRepository.findById("99")).thenReturn(Mono.empty());

        StepVerifier.create(productoUseCase.eliminarProducto("99"))
            .expectErrorMatches(error ->
                error instanceof RuntimeException &&
                error.getMessage().contains("Producto no encontrado")
            )
            .verify();
    }

    @Test
    void actualizarStock_cuandoExiste_debeActualizarStock() {
        Producto existente = Producto.builder().id("20").nombre("Big Mac").stock(100).build();
        Producto actualizado = Producto.builder().id("20").nombre("Big Mac").stock(200).build();

        when(productoRepository.findById("20")).thenReturn(Mono.just(existente));
        when(productoRepository.update(any(Producto.class))).thenReturn(Mono.just(actualizado));

        StepVerifier.create(productoUseCase.actualizarStock("20", 200))
            .expectNextMatches(p -> p.getStock() == 200)
            .verifyComplete();
    }

    @Test
    void obtenerTopStockPorSucursal_debeRetornarProductoConMasStockPorSucursal() {
        Franquicia franquicia = Franquicia.builder().id("1").nombre("McDonalds").build();
        Sucursal sucursal = Sucursal.builder().id("10").nombre("Sucursal Norte").build();
        Producto topProducto = Producto.builder().id("20").nombre("Big Mac").stock(100).sucursalId("10").build();

        when(franquiciaRepository.findById("1")).thenReturn(Mono.just(franquicia));
        when(sucursalRepository.findByFranquiciaId("1")).thenReturn(Flux.just(sucursal));
        when(productoRepository.findTopStockBySucursalId("10")).thenReturn(Mono.just(topProducto));

        StepVerifier.create(productoUseCase.obtenerTopStockPorSucursal("1"))
            .expectNextMatches(map ->
                map.get("sucursal").equals("Sucursal Norte") &&
                map.get("producto").equals("Big Mac") &&
                map.get("stock").equals(100)
            )
            .verifyComplete();
    }
}