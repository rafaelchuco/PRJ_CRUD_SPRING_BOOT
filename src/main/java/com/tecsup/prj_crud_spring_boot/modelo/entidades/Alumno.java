package com.tecsup.prj_crud_spring_boot.modelo.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "alumno")
public class Alumno {

    @Id
    @Column(name = "chr_alu_codigo", length = 10)
    private String codigo;

    @NotNull
    @Size(min = 2, max = 50)
    @Column(name = "vch_alu_nombre")
    private String nombre;

    @NotNull
    @Size(min = 2, max = 50)
    @Column(name = "vch_alu_apellidos")
    private String apellidos;

    @NotNull
    @Email
    @Size(max = 100)
    @Column(name = "vch_alu_email")
    private String email;

    @Size(max = 15)
    @Column(name = "vch_alu_telefono")
    private String telefono;

    @Min(16)
    @Max(100)
    @Column(name = "int_alu_edad")
    private int edad;

    public Alumno() {}

    public Alumno(String codigo, String nombre, String apellidos, String email, String telefono, int edad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.edad = edad;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
}
