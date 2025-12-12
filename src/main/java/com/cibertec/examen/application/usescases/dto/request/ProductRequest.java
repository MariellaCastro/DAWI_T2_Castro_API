package com.cibertec.examen.application.usescases.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    @NotNull(message = "nombre is required")
    @Size(min = 2, max = 100)
    private String nombreProducto;

    @NotNull(message = "cantidad is required")
    private Integer cantidad;

    @NotNull(message = "precio is required")
    private Double precioUnitario;

    @NotNull(message = "proveedorId is required")
    private Long proveedorId;
}

