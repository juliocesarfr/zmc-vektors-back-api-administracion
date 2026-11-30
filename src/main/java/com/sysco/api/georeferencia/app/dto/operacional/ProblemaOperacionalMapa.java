package com.sysco.api.georeferencia.app.dto.operacional;

import lombok.*;

// Columnas de public.fn_vektors_problemas_operacionales (PostgreSQL emapa_sm). Las fechas llegan en dd/mm/yyyy hh:mi.
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProblemaOperacionalMapa {
    private Integer id;
    private String nrosolicitud;
    private String codsuc;
    private String localidad;
    private String sector;
    private String fechasolicitud;
    private Integer problemaid;
    private String problema;
    private String tipoproblema;
    // GENERAL o PARTICULAR (plazo SUNASS); null = sin plazo en la norma.
    private String alcance;
    private Integer plazohoras;
    private String norma;
    private String prioridad;
    private String estado;
    private String modalidad;
    private String descripcion;
    private Long codcliente;
    private String atenderhasta;
    private String atendidoel;
    private Double horas;
    // ATIEMPO, FUERA, PENDIENTE, SINPLAZO o RECHAZADA.
    private String situacion;
    private Integer vencido;
    private Integer cantidadordenes;
    private String nroorden;
    private String tipotrabajo;
    private String causa;
    private String inicioorden;
    private String finorden;
    private String observaciondatos;
    // WGS84: del cliente (alcance particular, o general sin coordenada propia) o de la solicitud.
    private Double lon;
    private Double lat;
    private String origencoordenada;
    private String codigosunass;
    private Integer solicitudescliente;
    private String propietario;
    private String codsector;
    private String solicitante;
    private String direccion;
    private String codsuccliente;
}
