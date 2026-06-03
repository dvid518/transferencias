package com.example;

import com.example.Controller.Controlador;
import com.example.View.Vista;

public class Main {
    public static void main(String[] args) {
        Vista v=new Vista();
        Controlador c=new Controlador(v);
        c.start();
    }
}