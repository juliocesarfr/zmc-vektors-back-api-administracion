package com.sysco.api.georeferencia.app.dto.catastro;

import lombok.*;

// null = todos.
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FiltroAvanceCatastroRequest {
    private String codciclo;
    private String codsuc;
    private String codsector;
    private String estadoservicio;
}
