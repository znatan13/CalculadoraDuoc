package com.calculadora.Calculadora.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {
    public double suma(double a, double b){
        return a + b;
    }
    public double resta(double a, double b){
        return a - b;
    }
    public double multi(double a, double b){
        return a * b;
    }
    public double div(double a, double b){
        if (b == 0) {
            throw new ArithmeticException("Division por 0 no es posible.");
        }
        return a / b;
    }
}
