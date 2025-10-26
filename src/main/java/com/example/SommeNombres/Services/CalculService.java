package com.example.SommeNombres.Services;

import com.example.SommeNombres.Entities.Nombres;
import org.springframework.stereotype.Service;

@Service
public class CalculService {

    public double calculerSomme(Nombres nombres) {
        return nombres.getNombre1() + nombres.getNombre2();
    }
}
