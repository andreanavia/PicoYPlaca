package com.miempresa.picoyplaca.model;

public class placaExenta {
    private String placa;
    private String estado;
    private String ultimaActualizacion;

    public placaExenta(String placa, String estado, String ultimaActualizacion) {
        this.placa = placa;
        this.estado = estado;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    public void setUltimaActualizacion(String ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }
}
