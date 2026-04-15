package com.certamen.MartinezFelipe.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.certamen.MartinezFelipe.model.Incidencia;
import com.certamen.MartinezFelipe.repository.IncidenciaRepository;

@Service
public class IncidenciaService {
    @Autowired
    private IncidenciaRepository incidenciaRepository;

    public List<Incidencia> readAll(){
        return incidenciaRepository.listaIncidencias();
    }

    public Incidencia create(Incidencia incidencia){
        return incidenciaRepository.crearIncidencia(incidencia);
    }

    public Incidencia update(int id, Incidencia incidencia){
        return incidenciaRepository.editarIncidencia(id, incidencia);
    }

    public Incidencia readbyUsuario(String usuario){
        return incidenciaRepository.buscarporUsuario(usuario);
    }

    public Incidencia readbyId(int id){
        return incidenciaRepository.buscarporId(id);
    }

    public String delete(int id){
        if(incidenciaRepository.eliminarIncidencia(id)){
            return "Incidencia eliminada.";
        }
        return "No se pudo eliminar la Incidencia.";
    }

    public void seed(){
        incidenciaRepository.seed();
    }

}
