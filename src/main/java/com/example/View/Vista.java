package com.example.View;
import java.util.Scanner;
public class Vista {
    private final Scanner sc;
    public Vista() {
        this.sc=new Scanner(System.in);
    }

    public void msg(String msg) {
        System.out.println(msg);
    }

    public void err(String err) {
        System.err.printf("\n*** %s", err.toUpperCase());
    }

    public void adv(String adv) {
        System.err.printf("\n+++ %s", adv.toUpperCase());
    }

    public void tit(String tit) {
        System.out.printf("\n===== %s =====\n", tit.toUpperCase());
    }

    public void header(String header) {
        msg("\n"+header.toUpperCase());
    }

    public void icon(String icon) {
        System.out.print(icon);
    }

    public void opc() {
        System.out.print("-> ");
    }

    public void errOpcion() {
        err("Ingresa una opción válida");
    }

    public void division() {
        msg("\n- - - - - - - - - - - - - - - - - - - - - - - - - - - -");
    }

    public void intro() {
        System.out.println();
    }

    // menús
    public int showMenu() {
        division();
        tit("Menú");
        msg("[1] Estado de cuenta");
        msg("[2] Registrar Movimiento");
        msg("[3] Total Ingresos");
        msg("[4] Total Egresos");
        msg("[5] Ver historial");
        msg("[6] Editar movimiento");
        msg("[7] Buscar movimiento");
        msg("[0] Salir");
        opc();
        int opc=sc.nextInt();
        sc.nextLine();
        return opc;
    }

    public int regMovimiento() {
        division();
        tit("Selección de movimiento");
        msg("Ingreso [1] Egreso [2] -- Menú anterior [0]");
        opc();
        int opc=sc.nextInt();
        sc.nextLine();
        return opc;
    }

    public int showConfirmacion(String concepto, double monto, int dia, int mes, int ano) {
        division();
        tit("Confirmación");
        msg("Estás a punto de crear el siguiente movimiento:");
        msg("Concepto: "+concepto);
        msg("Monto: "+monto);
        msg("Fecha: "+dia+"-"+mes+"-"+ano);
        return showMenuConfirmacion();
    }

    public int showMenuConfirmacion() {
        division();
        tit("Editar un valor");
        msg("[1] Concepto");
        msg("[2] Monto");
        msg("[3] Dia");
        msg("[4] Mes");
        msg("[5] Año");
        msg("[6] Confirmar");
        msg("[0] Cancelar movimiento");
        opc();
        return sc.nextInt();
    }

    public int showMenuEdicion() {
        division();
        tit("Editar un valor");
        msg("[1] Concepto");
        msg("[2] Monto");
        msg("[3] Dia");
        msg("[4] Mes");
        msg("[5] Año");
        msg("[0] Cerrar edición");
        opc();
        return sc.nextInt();
    }

    public int showBusqueda() {
        division();
        tit("Buscar Movimiento:");
        icon("Ingrese ID: ");
        opc();
        int opc=sc.nextInt();
        sc.nextLine();
        return opc;
    }

    // datos
    public String askConcepto() {
        intro();
        icon("Concepto ");
        opc();
        return sc.nextLine();
    }

    public double askMonto() {
        intro();
        icon("Monto");
        opc();
        return sc.nextDouble();
    }

    public int askDia() {
        intro();
        icon("Día");
        opc();
        return sc.nextInt();
    }

    public int askMes() {
        intro();
        icon("Mes");
        opc();
        return sc.nextInt();
    }

    public int askAno() {
        intro();
        icon("Año");
        opc();
        return sc.nextInt();
    }

}