package com.calculadora.Calculadora.controller;

import org.springframework.web.bind.annotation.RestController;

import com.calculadora.Calculadora.service.CalculadoraService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {
    
    @Autowired
    private CalculadoraService CalculadoraService;

    @GetMapping("/suma")
    public double suma(@RequestParam("a") double a, @RequestParam("b") double b) {
        return CalculadoraService.suma(a, b);
    }

    @GetMapping("/resta")
    public double resta(@RequestParam("a") double a, @RequestParam("b") double b) {
        return CalculadoraService.resta(a, b);
    }

    @GetMapping("/multiplicar")
    public double multi(@RequestParam("a") double a, @RequestParam("b") double b) {
        return CalculadoraService.multi(a, b);
    }

    @GetMapping("/dividir")
    public double div(@RequestParam("a") double a, @RequestParam("b") double b) {
        return CalculadoraService.div(a, b);
    }
    
}
