package com.sysco.api.georeferencia.app.dto.catastro;

import com.sysco.api.georeferencia.app.dto.lecturas.ConCoordenadas;
import lombok.*;

// Columnas de usp_vektors_avance_catastro y las coordenadas del GIS.
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteAvanceCatastroMapa implements ConCoordenadas {
    private String codsuc;
    private String nombresucursal;
    private String codsector;
    private String nombresector;
    private String codmza;
    private String nrolote;
    private String nrosublote;
    private Integer codcliente;
    private String propietario;
    private String descripcioncorta;
    private String descripcioncalle;
    private String nrocalle;
    private String nromed;
    private String estadoservicio;
    private String nombreestadoservicio;
    private String catetar;
    // 1 = ya se tomó su catastro (clientes.catastrotomado), 0 = falta.
    private Integer catastrotomado;

    // Coordenadas PostgreSQL
    private Double lon;
    private Double lat;
    private Double lonpredio;
    private Double latpredio;
}
