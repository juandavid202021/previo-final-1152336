package com.ufps.examenfinal.solicitudes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SolicitudDTO {

    @NotNull(message = "El tipo es obligatorio")
    private Solicitud.TipoSolicitud tipo;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    public Solicitud.TipoSolicitud getTipo() { return tipo; }
    public void setTipo(Solicitud.TipoSolicitud tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
