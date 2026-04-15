package com.certamen.MartinezFelipe.controller;

import java.lang.annotation.Repeatable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certamen.MartinezFelipe.model.Incidencia;
import com.certamen.MartinezFelipe.service.IncidenciaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping ("api/v1/incidencias")
public class IncidenciaController {
    @Autowired
    private IncidenciaService incidenciaService;

    @PostMapping()
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody Incidencia incidencia) {
        try {
            Incidencia i=incidenciaService.create(incidencia);
            return ResponseEntity.status(HttpStatus.CREATED).body(i);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se pudo crear la incidencia. Verifique los datos: "+ e.getMessage());
        }
    }

    @GetMapping()
    public ResponseEntity<?> getIncidencia() {
        List<Incidencia> lista=incidenciaService.readAll();
        return ResponseEntity.ok(lista);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> putIncidencia(@PathVariable int id,@Valid @RequestBody Incidencia incidencia) {
        Incidencia i=incidenciaService.update(id, incidencia);
        if(i==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: La Incidencia con ID "+ id +" no existe");
        }
        return ResponseEntity.ok(i);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidenciaReadbyId(@PathVariable int id) {
        Incidencia i=incidenciaService.readbyId(id);
        if(i==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: La Incidencia con ID "+ id +" no existe");
        }
        return ResponseEntity.ok(i);
    }

    @GetMapping("usuario/{usuario}")
    public ResponseEntity<?> getIncidenciaReadbyFecha(@PathVariable String usuario) {
        Incidencia i=incidenciaService.readbyUsuario(usuario);
        if(i==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: La Incidencia con usuario "+ usuario +" no existe");
        }
        return ResponseEntity.ok(i);
    }

    @DeleteMapping("eliminar/{id}")
    public ResponseEntity<String> deleteIncidencia(@PathVariable int id){
        try {
            incidenciaService.delete(id);
            return ResponseEntity.ok("Incidencia eliminada correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontro la incidencia con Id "+id+" paraeliminar.");
        }
    }

    // Crear incidencias de prueba 
    @GetMapping("seed")
    public String seed() {
        incidenciaService.seed();
        return "Incidencias Creadas";
    }
    
    
}
