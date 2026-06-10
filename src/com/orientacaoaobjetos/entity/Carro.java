package com.orientacaoaobjetos.entity;

public class Carro {
    public String marca;
    public String modelo;
    public double valor;
    public static int quantiaCriada= 0;


    @Override
    public String toString() {

        return "Carro da marca " +marca + " de modelo " +modelo + " com valor de "+valor;
    }
}


