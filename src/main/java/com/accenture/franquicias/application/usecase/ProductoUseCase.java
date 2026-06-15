package com.accenture.franquicias.application.usecase;

import lombok.RequiredArgsConstructor;
import com.accenture.franquicias.domain.repository.ProductoRepository;
import com.accenture.franquicias.domain.model.Producto;
import reactor.core.publisher.Mono;
import com.accenture.franquicias.domain.repository.SucursalRepository;
import reactor.core.publisher.Flux;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.accenture.franquicias.domain.repository.FranquiciaRepository;

@Service
@RequiredArgsConstructor
public class ProductoUseCase {

    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;
    private final FranquiciaRepository franquiciaRepository;

    public Mono<Producto> agregarProducto(String sucursalId, Producto producto) {
        return sucursalRepository.findById(sucursalId)
                .switchIfEmpty(Mono.error(new RuntimeException("Sucursal no encontrada")))
                .flatMap(sucursal -> {
                    producto.setSucursalId(sucursalId);
                    return productoRepository.save(producto);
                });
    }

    public Mono<Void> eliminarProducto(String id) {
        return productoRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .flatMap(producto -> productoRepository.deleteById(id));

    }

    public Mono<Producto> actualizarStock(String id, int nuevoStock) {
        return productoRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .flatMap(producto -> {
                    producto.setStock(nuevoStock);
                    return productoRepository.update(producto);
                });
    }

    public Mono<Producto> actualizarNombre(String id, String nuevoNombre) {
        return productoRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .flatMap(producto -> {
                    producto.setNombre(nuevoNombre);
                    return productoRepository.update(producto);
                });
    }

    public Flux<Map<String, Object>> obtenerTopStockPorSucursal(String franquiciaId) {
        return franquiciaRepository.findById(franquiciaId)
                .switchIfEmpty(Mono.error(new RuntimeException("Franquicia no encontrada")))
                .flatMapMany(franquicia -> sucursalRepository.findByFranquiciaId(franquiciaId))
                .flatMap(sucursal -> productoRepository.findTopStockBySucursalId(sucursal.getId())
                        .map(producto -> Map.of(
                                "sucursalId", sucursal.getId(),
                                "sucursal", sucursal.getNombre(),
                                "productoId", producto.getId(),
                                "producto", producto.getNombre(),
                                "stock", producto.getStock())));
    }
}