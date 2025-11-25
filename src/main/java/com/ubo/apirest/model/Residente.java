package com.ubo.apirest.model;

public class Residente {

    private String idRut;
    private String tipoContrato;
    private int idDepartamento;

    public Residente() {
    }

    public String getIdRut() {
        return idRut;
    }

    public void setIdRut(String idRut) {
        this.idRut = idRut;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public int getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(int idDepartamento) {
        this.idDepartamento = idDepartamento;
    }
}