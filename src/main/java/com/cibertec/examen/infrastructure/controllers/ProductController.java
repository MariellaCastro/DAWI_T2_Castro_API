package com.cibertec.examen.infrastructure.controllers;

import com.cibertec.examen.application.usescases.dto.request.ProductRequest;
import com.cibertec.examen.application.usescases.dto.response.ProductResponse;
import com.cibertec.examen.application.usescases.dto.response.SupplierResponse;
import com.cibertec.examen.application.usescases.interfaces.IProductInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/producto")
@RequiredArgsConstructor
public class ProductController {

    private final IProductInterface productInterface;

    @GetMapping("/list")
    public ResponseEntity<List<ProductResponse>> listAllProductos() {
        return ResponseEntity.ok(productInterface.getAllProductos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductoById(@PathVariable String id) {
        Long idProd = Long.parseLong(id);
        ProductResponse producto = productInterface.getProductoById(idProd);
        return ResponseEntity.ok(producto);
    }

    @PostMapping("/save")
    public ResponseEntity<ProductResponse> saveProducto(@Valid @RequestBody ProductRequest productoRequest) {
        ProductResponse productoGuardado = productInterface.saveProducto(productoRequest);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(productoGuardado.getId())
                .toUri();

        return ResponseEntity.created(location).body(productoGuardado);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable Long id) {
        productInterface.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/proveedores")
    public ResponseEntity<List<SupplierResponse>> listProveedores() {
        return ResponseEntity.ok(productInterface.getAllProveedores());
    }

    @GetMapping("/por-proveedor")
    public ResponseEntity<List<ProductResponse>> productosPorProveedor(@RequestParam String criterio) {
        return ResponseEntity.ok(productInterface.listarProductosPorProveedor(criterio));
    }
}