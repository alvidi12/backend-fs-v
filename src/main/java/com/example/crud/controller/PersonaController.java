package com.example.crud.controller;

import java.util.List;
import com.example.crud.model.Persona;
import com.example.crud.repository.PersonaRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/personas")
@CrossOrigin("*") //perimite llamadas desde el frontend

public class PersonaController {

    private final PersonaRepository repo;

    //constructor
    public PersonaController(PersonaRepository repo){
        this.repo = repo;
    }

    //Listar
    @GetMapping
    public List<Persona>listar(){
    return repo.findAll();
    }

    //Guardar
    @GetMapping
    public Persona guardar(@RequestBody Persona persona){
        return repo.save(persona);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repo.deleteById(id);
    }

}
