package com.cibertec.examen.application.usescases.implementation;

import com.cibertec.examen.application.usescases.dto.request.ProductRequest;
import com.cibertec.examen.application.usescases.dto.response.ProductResponse;
import com.cibertec.examen.application.usescases.dto.response.SupplierResponse;
import com.cibertec.examen.application.usescases.interfaces.IProductInterface;
import com.cibertec.examen.domain.services.interfaces.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductImplementation implements IProductInterface {

    private final IProductService iProductService;

    @Override
    public List<ProductResponse> getAllProductos() {
        return iProductService.getAllProductosServices();
    }

    @Override
    public ProductResponse saveProducto(ProductRequest productoRequest) {
        return iProductService.saveProductoServices(productoRequest);
    }

    @Override
    public ProductResponse getProductoById(Long id) {
        return iProductService.getProductoByIdServices(id);
    }

    @Override
    public void deleteProducto(Long id) {
        iProductService.deleteProductoServices(id);
    }

    @Override
    public List<SupplierResponse> getAllProveedores() {
        return iProductService.getAllProveedoresServices();
    }

    @Override
    public List<ProductResponse> listarProductosPorProveedor(String criterio) {
        return iProductService.listarProductosPorProveedorServices(criterio);
    }
}
