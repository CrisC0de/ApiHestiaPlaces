package com.ubo.apirest.model;

public class Persona {
    private String Id_Rut;
    private String Nombre;
    private String Apaterno;
    private String Amaterno;
    private String Numero_contacto_p;
    private String Correo_electronico_p;

    public Persona() {}

    // Getters y Setters
    public String getIdRut() { return Id_Rut; }
    public void setIdRut(String idRut) { this.Id_Rut = idRut; }
    public String getNombre() { return Nombre; }
    public void setNombre(String nombre) { this.Nombre = nombre; }
    public String getApaterno() { return Apaterno; }
    public void setApaterno(String apaterno) { this.Apaterno = apaterno; }
    public String getAmaterno() { return Amaterno; }
    public void setAmaterno(String amaterno) { this.Amaterno = amaterno; }
    public String getNumeroContactoP() { return Numero_contacto_p; }
    public void setNumeroContactoP(String numeroContactoP) { this.Numero_contacto_p = numeroContactoP; }
    public String getCorreoElectronicoP() { return Correo_electronico_p; }
    public void setCorreoElectronicoP(String correoElectronicoP) { this.Correo_electronico_p = correoElectronicoP; }
}