package com.sysco.api.georeferencia.app.dto.operacional;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FiltroProblemasOperacionalesRequest {
    private String fechaini;    // 'yyyy-MM-dd HH:mm:ss'
    private String fechafin;    // 'yyyy-MM-dd HH:mm:ss'
    private String codsuc;      // sucursal del número de solicitud (001, 006, 007, 008) | null = todas
    private Long codcliente;    // null o 0 = todos
    private String ubigeo;      // localidad (código de ubigeo) | null = todas
    private String alcance;     // GENERAL, PARTICULAR o COMERCIAL | null = todos
    private String problemas;   // ids de operacional.problema separados por coma (una opción de la lista) | null = todos
}
