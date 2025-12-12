package com.cibertec.examen.domain.services.interfaces;

import com.cibertec.examen.application.usescases.dto.request.ProductRequest;
import com.cibertec.examen.application.usescases.dto.response.ProductResponse;
import com.cibertec.examen.application.usescases.dto.response.SupplierResponse;

import java.util.List;

public interface IProductService {
    List<ProductResponse> getAllProductosServices();
    ProductResponse saveProductoServices(ProductRequest productRequest);
    ProductResponse getProductoByIdServices(Long id);
    void deleteProductoServices(Long id);
    List<SupplierResponse> getAllProveedoresServices();
    List<ProductResponse> listarProductosPorProveedorServices(String criterio);
}

