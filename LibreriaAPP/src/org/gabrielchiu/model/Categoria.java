
package org.gabrielchiu.model;

public class Categoria {
    /*
    encapsulacion: public, private, protectes set y get 
    clas basica = POJO: objeto simple de Java 
    ESTRUCTURA DE POJO: atributos, constructores(vacio y lleno), sertters y getters
   */
    private int idCATEGORIA;
    private String nombreCATEGORIA;

    public Categoria() {
    }

    public Categoria(int idCATEGORIA, String nombreCATEGORIA) {
        this.idCATEGORIA = idCATEGORIA;
        this.nombreCATEGORIA = nombreCATEGORIA;
    }

    public String getNombreCATEGORIA() {
        return nombreCATEGORIA;
    }

    public void setNombreCATEGORIA(String nombreCATEGORIA) {
        this.nombreCATEGORIA = nombreCATEGORIA;
    }

    public int getIdCATEGORIA() {
        return idCATEGORIA;
    }

    public void setIdCATEGORIA(int idCATEGORIA) {
        this.idCATEGORIA = idCATEGORIA;
    }
    
    
    
}