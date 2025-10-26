package com.example.SommeNombres.Controller;


import com.example.SommeNombres.Entities.Nombres;
import com.example.SommeNombres.Services.CalculService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/calcul")
public class CalculateurController {

    private CalculService calculService;
    public CalculateurController(CalculService calculService) {
        this.calculService = calculService;
    }

    @PostMapping("/somme")
    public ResponseEntity<Double> calculerSomme(@RequestBody Nombres nombres) {
        double somme = calculService.calculerSomme(nombres);
        return ResponseEntity.ok(somme);
    }
}