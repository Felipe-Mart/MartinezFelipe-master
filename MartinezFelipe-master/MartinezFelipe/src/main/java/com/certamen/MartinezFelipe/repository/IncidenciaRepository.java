package com.certamen.MartinezFelipe.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.certamen.MartinezFelipe.model.Incidencia;

@Repository
public class IncidenciaRepository {
    private List<Incidencia> incidencias= new ArrayList<>();

    public List<Incidencia> listaIncidencias(){
        return incidencias;
    }

    public Incidencia crearIncidencia(Incidencia incidencia){
        incidencias.add(incidencia);
        return incidencia;
    }

    public Incidencia buscarporId(int id){
        for (Incidencia incidencia : incidencias) {
            if(incidencia.getId()==id){
                return incidencia;
            }
        }
        return null;
    }

    public Incidencia buscarporUsuario(String usuario){
        for (Incidencia incidencia : incidencias) {
            if(incidencia.getUsuario().equalsIgnoreCase(usuario)){
                return incidencia;
            }
        }
        return null;
    }

    public Incidencia editarIncidencia(int id, Incidencia incidencia){
        Incidencia buscada=buscarporId(id);
        if(buscada!=null){
            buscada.setDescipcion(incidencia.getDescipcion());
            buscada.setEstado(incidencia.getEstado());
            buscada.setNivelPrioridad(incidencia.getNivelPrioridad());
            buscada.setUsuario(incidencia.getUsuario());
            buscada.setFechaRegistro(incidencia.getFechaRegistro());;
            return buscada;
        }
        return null;
    }

    public boolean eliminarIncidencia(int id){
        return incidencias.removeIf(b->b.getId()==id);
    }

    public void seed(){
        incidencias.add(new Incidencia("No puedo registrarme en la plataforma","En curso","Bajo","Cliente","15/04/2026"));
        incidencias.add(new Incidencia("No puedo ingresar en la plataforma","En curso","Bajo","Cliente","10/04/2026"));
        incidencias.add(new Incidencia("Error al ingresar datos","En curso","Bajo","Cliente","15/04/2026"));
        incidencias.add(new Incidencia("No valida datos ingresados","En curso","Medio","Cliente","22/04/2026"));
        incidencias.add(new Incidencia("Sistema dejo de funcionar por un momento","Finalizado","Alto","Administrador","28/04/2026"));
        incidencias.add(new Incidencia("Prueba de error","En curso","Bajo","Soporte","14/04/2026"));
    }
}
