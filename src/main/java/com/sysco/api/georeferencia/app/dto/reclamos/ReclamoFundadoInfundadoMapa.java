package com.sysco.api.georeferencia.app.dto.reclamos;

import com.sysco.api.georeferencia.app.dto.lecturas.ConCoordenadas;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReclamoFundadoInfundadoMapa implements ConCoordenadas {
    private String codsuc;
    private String codsede;
    private String codciclo;
    private String codsector;
    private String sucursal;
    private Integer nroreclamo;
    private Integer codcliente;
    private String propietario;
    private String reclamante;
    private String fecharec;
    private String codreclamo;
    private String tiporeclamo;
    private String destiporeclam;
    private String direccion;
    private String desoficina;
    private String estadorec;
    private String estadoreclamo;
    private String medioreclamo;
    private String mesanio;
    private Double montoreclamo;
    private String fechaate;
    // Fechas que propone el sistema: inspección programada y citación a conciliación.
    private String fechainspeccionprogramada;
    private String fechacitacion;
    // Lo que imprime el Formato 2: horas de las citas (la fecha máxima de notificación es fechalimitenotificacion).
    private String horainspeccionprogramada;
    private String horainspeccionhasta;
    private String horacitacion;
    private String fecharesolconcil;
    private Integer asistioconciliacion;
    private String fechares;
    private String fechamaxresol;
    private String fechanotificares;
    private String fechalimitenotificacion;
    // Días hábiles desde la fecha del reclamo.
    private Integer diasplazo;
    private Integer diasresolucion;
    private Integer diasnotificacion;
    // SP silencio positivo, SN sin notificación registrada (vencido), FP fuera de plazo, SF notificado sin fecha, AL al límite, PN pendiente de notificar, EP en plazo, NA no aplica.
    private String estadoplazo;
    // 1 = fundado, 0 = infundado.
    private Integer resultado;
    private Integer improcedente;
    private String razonfundado;
    private Integer resultadoprimera;
    private Integer resultadoreconsideracion;
    private String fecharesolrecon;
    private String fechanotificarecon;
    // Plazos que fija el sistema al presentar la reconsideración y fecha en que se registró su resolución.
    private String fechapresentarecon;
    private String fechamaxresolrecon;
    private String fechalimitenotificarecon;
    private String fecharegistroresolrecon;
    private Integer resultadoapelacion;
    private String fecharesolapela;
    private String fechanotificaapela;
    private String fechapresentaapela;
    private String fechamaxenvioapela;
    private Integer revocado;
    // SI, NO, NA (la conciliación no se notifica).
    private String notificacion;
    private Integer procesado;
    // 1 = el reclamo tiene marcada una nulidad.
    private Integer nulidad;
    private Integer reclamoscliente;
    private Integer cantidadrebajas;
    private Integer nrorebaja;
    private Double totalreba;
    private String fecharebaja;
    // 1 = la rebaja se enlazó por los meses reclamados, no por el número de reclamo.
    private Integer rebajaestimada;
    private String inspector;
    private String notificador;
    private String usuarioresolvio;
    private String fechainspeccion;
    // Día en que se digitó la inspección externa.
    private String fecharegistroinspeccion;
    private String resultadoinspeccion;
    // Inspección interna (texto recortado a 300) y externa (observación del medidor, recortada a 200).
    private String observacioninspeccion;
    private String observacionmedidor;

    // Coordenadas PostgreSQL
    private Double lon;
    private Double lat;
    private Double lonpredio;
    private Double latpredio;
}
