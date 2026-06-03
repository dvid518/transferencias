package com.example.Model;

public class Movimiento {
    private String concepto;
    private double monto;
    private int dia;
    private int mes;
    private int ano;
    private boolean greso;

    public Movimiento(String concepto, double monto, int dia, int mes, int ano, boolean greso) {
        this.concepto=concepto;
        this.monto=monto;
        this.dia=dia;
        this.mes=mes;
        this.ano=ano;
        this.greso=greso;
    }

    // setters
    public void setConcepto(String concepto) {
        this.concepto=concepto;
    }

    public void setMonto(double monto) {
        this.monto=monto;
    }

    public void setDia(int dia) {
        this.dia=dia;
    }

    public void setMes(int mes) {
        this.mes=mes;
    }

    public void setAno(int ano) {
        this.ano=ano;
    }

    public void setGreso(boolean greso) {
        this.greso=greso;
    }
    
    // getters
    public String getConcepto() {
        return concepto;
    }

    public double getMonto() {
        return monto;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    public String getFecha() {
        return dia+"-"+mes+"-"+ano;
    }

    public boolean getGreso() {
        return greso;
    }
}