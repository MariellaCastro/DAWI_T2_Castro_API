package com.cibertec.examen.infrastructure.database.repositories;

import com.cibertec.examen.infrastructure.database.dto.SupplierEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends CrudRepository<SupplierEntity, Long> {
}
