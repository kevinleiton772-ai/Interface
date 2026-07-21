
package com.mycompany.practica.modelo;

public class Direccion {
    private int idDireccion;
    private String calle;
    private String ciudad;
    private int codigoPostal;
    private Pais pais;

    public Direccion() {
    }

    public Direccion(int idDireccion, String calle, String ciudad, int codigoPostal, Pais pais) {
        this.idDireccion = idDireccion;
        this.calle = calle;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = pais;
    }

    public int getIdDireccion() {
        return idDireccion;
    }

    public String getCalle() {
        return calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getCodigoPostal() {
        return codigoPostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setCodigoPostal(int codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }


    @Override
    public String toString() {
        return  "Calle:" + calle +"\n"+ 
                "Ciudad:" + ciudad +"\n"+  
                "Código Postal:" + codigoPostal +"\n"+ 
                "País:" + pais.getNombre();
    }
    
    
}
