package mx.com.edu.utez.Practica.examen.feature.controller;


import mx.com.edu.utez.Practica.examen.feature.service.PartidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/partidas")
@RestController
public class PartidaController {
    @Autowired
    private PartidaService service;





}
