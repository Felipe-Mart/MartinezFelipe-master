package com.certamen.MartinezFelipe.model;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
@NoArgsConstructor

public class Incidencia {
    private static final AtomicInteger contador= new AtomicInteger(1);

    private int id;

    @NotBlank(message = "La descripcion es obligatorio")
    @Size(min = 10, max = 150, message = "La descipcion debe tener entre 10 y 150 caracteres")
    private String descipcion;

    @NotBlank(message = "El estado es obligatorio")
    @Size(min = 5, max = 30, message = "El estado debe tener entre 5 y 30 caracteres")
    private String estado;

    @NotBlank(message = "El nivel de prioridad es obligatorio")
    @Size(min = 5, max = 30, message = "El nivel de prioridad debe tener entre 5 y 30 caracteres")
    private String nivelPrioridad;

    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 5, max = 30, message = "El usuario debe tener entre 5 y 30 caracteres")
    private String usuario;

    @NotBlank(message = "La fecha de registro es obligatorio")
    @Size(min = 5, max = 30, message = "La fecha de registro debe tener entre 5 y 30 caracteres")
    private String fechaRegistro;

    public Incidencia (String descripcion, String estado, String nivelPrioridad, String usuario, String fechaRegistro){
        this.id=contador.getAndIncrement();
        this.descipcion=descripcion;
        this.estado=estado;
        this.nivelPrioridad=nivelPrioridad;
        this.usuario=usuario;
        this.fechaRegistro=fechaRegistro;
    }

}
