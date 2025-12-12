package com.cibertec.examen.application.usescases.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Long proveedorId;

    private String nombreProveedor;
    private String direccionProveedor;
    private String apoderadoLegalProveedor;
}