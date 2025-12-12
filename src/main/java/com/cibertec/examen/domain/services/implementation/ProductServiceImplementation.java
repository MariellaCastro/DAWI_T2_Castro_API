package com.cibertec.examen.domain.services.implementation;

import com.cibertec.examen.application.usescases.dto.request.ProductRequest;
import com.cibertec.examen.application.usescases.dto.response.ProductResponse;
import com.cibertec.examen.application.usescases.dto.response.SupplierResponse;
import com.cibertec.examen.domain.services.interfaces.IProductService;
import com.cibertec.examen.infrastructure.database.dto.ProductEntity;
import com.cibertec.examen.infrastructure.database.dto.SupplierEntity;
import com.cibertec.examen.infrastructure.database.repositories.ProductRepository;
import com.cibertec.examen.infrastructure.database.repositories.SupplierRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements IProductService {

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;
    private final ObjectMapper objectMapper;

    @Override
    public List<ProductResponse> getAllProductosServices() {
        Iterable<ProductEntity> list = productRepository.findAll();
        List<ProductResponse> response = new ArrayList<>();
        for (ProductEntity p : list) {
            ProductResponse pr = objectMapper.convertValue(p, ProductResponse.class);
            if (p.getProveedor() != null) {
                pr.setProveedorId(p.getProveedor().getId());
                pr.setNombreProveedor(p.getProveedor().getNombreProveedor());
                pr.setDireccionProveedor(p.getProveedor().getDireccion());
                pr.setApoderadoLegalProveedor(p.getProveedor().getApoderadoLegal());
            }
            response.add(pr);
        }
        return response;
    }

    @Override
    public ProductResponse saveProductoServices(ProductRequest productoRequest) {
        // convert request a entity y setear proveedor
        ProductEntity entity = objectMapper.convertValue(productoRequest, ProductEntity.class);
        SupplierEntity prov = supplierRepository.findById(productoRequest.getProveedorId())
                .orElseThrow(() -> new IllegalArgumentException("Proveedor no existe"));
        entity.setProveedor(prov);
        ProductEntity saved = productRepository.save(entity);
        ProductResponse resp = objectMapper.convertValue(saved, ProductResponse.class);
        if (saved.getProveedor() != null) {
            resp.setProveedorId(saved.getProveedor().getId());
            resp.setNombreProveedor(saved.getProveedor().getNombreProveedor());
            resp.setDireccionProveedor(saved.getProveedor().getDireccion());
            resp.setApoderadoLegalProveedor(saved.getProveedor().getApoderadoLegal());
        }
        return resp;
    }

    @Override
    public ProductResponse getProductoByIdServices(Long id) {
        ProductEntity entity = productRepository.findById(id).orElseThrow();
        ProductResponse resp = objectMapper.convertValue(entity, ProductResponse.class);
        if (entity.getProveedor() != null) {
            resp.setProveedorId(entity.getProveedor().getId());
            resp.setNombreProveedor(entity.getProveedor().getNombreProveedor());
            resp.setDireccionProveedor(entity.getProveedor().getDireccion());
            resp.setApoderadoLegalProveedor(entity.getProveedor().getApoderadoLegal());
        }
        return resp;
    }

    @Override
    public void deleteProductoServices(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<SupplierResponse> getAllProveedoresServices() {
        Iterable<SupplierEntity> list = supplierRepository.findAll();
        List<SupplierResponse> response = new ArrayList<>();
        for (SupplierEntity p : list) {
            response.add(objectMapper.convertValue(p, SupplierResponse.class));
        }
        return response;
    }

    @Override
    public List<ProductResponse> listarProductosPorProveedorServices(String criterio) {
        // criterio puede ser id (numeric) o nombreProveedor
        List<ProductResponse> result = new ArrayList<>();
        try {
            Long id = Long.parseLong(criterio);
            Iterable<ProductEntity> prods = productRepository.findByProveedorId(id);
            for (ProductEntity p : prods) {
                ProductResponse pr = objectMapper.convertValue(p, ProductResponse.class);
                if (p.getProveedor() != null) {
                    pr.setNombreProveedor(p.getProveedor().getNombreProveedor());
                    pr.setDireccionProveedor(p.getProveedor().getDireccion());
                    pr.setApoderadoLegalProveedor(p.getProveedor().getApoderadoLegal());
                    pr.setProveedorId(p.getProveedor().getId());
                }
                result.add(pr);
            }
            return result;
        } catch (NumberFormatException ex) {
            // buscar por nombre (contenga)
            Iterable<ProductEntity> prods = productRepository.findByProveedorNombreProveedorContainingIgnoreCase(criterio);
            for (ProductEntity p : prods) {
                ProductResponse pr = objectMapper.convertValue(p, ProductResponse.class);
                if (p.getProveedor() != null) {
                    pr.setNombreProveedor(p.getProveedor().getNombreProveedor());
                    pr.setDireccionProveedor(p.getProveedor().getDireccion());
                    pr.setApoderadoLegalProveedor(p.getProveedor().getApoderadoLegal());
                    pr.setProveedorId(p.getProveedor().getId());
                }
                result.add(pr);
            }
            return result;
        }
    }
}
