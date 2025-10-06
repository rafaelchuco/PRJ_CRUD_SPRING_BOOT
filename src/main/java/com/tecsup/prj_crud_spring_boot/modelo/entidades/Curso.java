package com.tecsup.prj_crud_spring_boot.modelo.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "curso")
@NamedStoredProcedureQueries({
        @NamedStoredProcedureQuery(name = "Curso.insertar", procedureName = "sp_ins_curso",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "cod", type = String.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "nom", type = String.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "cre", type = Integer.class)
                }),
        @NamedStoredProcedureQuery(name = "Curso.actualizar", procedureName = "sp_upd_curso",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "cod", type = String.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "nom", type = String.class),
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "cre", type = Integer.class)
                }),
        @NamedStoredProcedureQuery(name = "Curso.eliminar", procedureName = "sp_del_curso",
                parameters = {
                        @StoredProcedureParameter(mode = ParameterMode.IN, name = "cod", type = String.class)
                })
})
public class Curso {

    @Id
    @Column(name = "chr_cur_codigo", length = 3)
    private String codigo;

    @NotNull
    @Size(min = 2, max = 50)
    @Column(name = "vch_cur_nombre")
    private String nombre;

    @Min(1)
    @Max(10)
    @Column(name = "int_cur_creditos")
    private int creditos;

    public Curso() {}

    public Curso(String codigo, String nombre, int creditos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
}
