package com.cibertec.examen.infrastructure.database.repositories;

import com.cibertec.examen.infrastructure.database.dto.ProductEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, Long> {

    // Buscar todos los productos cuyo proveedor tenga ese id
    List<ProductEntity> findByProveedorId(Long proveedorId);

    // Buscar por nombre de proveedor (containing) - para criterios por nombre
    List<ProductEntity> findByProveedorNombreProveedorContainingIgnoreCase(String nombreProveedor);
}
