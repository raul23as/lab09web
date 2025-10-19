package com.tecsup.prj_crud_spring_boot_mongodb.modelo.documents;

import org.springframework.data.annotation.Id;

public class Curso {
    @Id
    private String id;
    private String nombre;
    private String Creditos;

    public Curso() {
    }
    public Curso(String id, String nombre, String Creditos) {
        this.id = id;
        this.nombre = nombre;
        this.Creditos = Creditos;
    }

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getCreditos() {return Creditos;}
    public void setCreditos(String Creditos) {this.Creditos = Creditos;}

    @Override
    public String toString() {
        return "Curso{" + "id=" + id + ", nombre=" + nombre + ", Creditos=" + Creditos + '}';
    }
}
