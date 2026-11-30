package com.sysco.api.georeferencia.app.dto.operacional;

import lombok.*;

/** Una opción de los filtros de la ventana: LOCALIDAD (código de ubigeo) o PROBLEMA (ids separados por coma). */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OpcionFiltroOperacional {
    private String tipo;
    private String codigo;
    private String descripcion;
    private String alcance;
    private String codigosunass;
}
