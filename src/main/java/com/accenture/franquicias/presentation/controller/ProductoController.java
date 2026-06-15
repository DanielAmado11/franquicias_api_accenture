package com.accenture.franquicias.presentation.controller;

import com.accenture.franquicias.application.usecase.ProductoUseCase;
import com.accenture.franquicias.domain.model.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoUseCase productoUseCase;

    // POST /api/sucursales/{sucursalId}/productos
    @PostMapping("/sucursales/{sucursalId}/productos")
    // @ResponseStatus(HttpStatus.CREATED)
    public Mono<Producto> agregar(
            @PathVariable String sucursalId,
            @RequestBody Producto producto) {
        return productoUseCase.agregarProducto(sucursalId, producto);
    }

    // DELETE /api/productos/{id}
    @DeleteMapping("/productos/{id}")
    // @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public Mono<Void> eliminar(@PathVariable String id) {
        return productoUseCase.eliminarProducto(id);
    }

    // PATCH /api/productos/{id}/stock
    @PatchMapping("/productos/{id}/stock")
    public Mono<Producto> actualizarStock(
            @PathVariable String id,
            @RequestBody Producto producto) {
        return productoUseCase.actualizarStock(id, producto.getStock());
    }

    // PATCH /api/productos/{id}/nombre
    @PatchMapping("/productos/{id}/nombre")
    public Mono<Producto> actualizarNombre(
            @PathVariable String id,
            @RequestBody Producto producto) {
        return productoUseCase.actualizarNombre(id, producto.getNombre());
    }

    // GET /api/franquicias/{franquiciaId}/top-stock
    @GetMapping("/franquicias/{franquiciaId}/top-stock")
    public Flux<Map<String, Object>> topStock(@PathVariable String franquiciaId) {
        return productoUseCase.obtenerTopStockPorSucursal(franquiciaId);
    }
}