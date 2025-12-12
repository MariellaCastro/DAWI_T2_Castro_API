package com.cibertec.examen.application.usescases.interfaces;

import com.cibertec.examen.application.usescases.dto.request.ProductRequest;
import com.cibertec.examen.application.usescases.dto.response.ProductResponse;
import com.cibertec.examen.application.usescases.dto.response.SupplierResponse;

import java.util.List;

public interface IProductInterface {
    List<ProductResponse> getAllProductos();
    ProductResponse saveProducto(ProductRequest productoRequest);
    ProductResponse getProductoById(Long id);
    void deleteProducto(Long id);
    List<SupplierResponse> getAllProveedores();
    List<ProductResponse> listarProductosPorProveedor(String criterio);
}

