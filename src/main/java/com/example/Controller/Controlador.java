package com.example.Controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

import com.example.Model.Movimiento;
import com.example.View.Vista;

public class Controlador {
    private final Vista v;
    private final ArrayList<Movimiento> movimientos;
    private final String ruta="src/data/movimientos.csv";

    public Controlador(Vista v) {
        this.v=v;
        this.movimientos=new ArrayList<>();
    }

    // pesistencia
    public void uploadCSV() {
        movimientos.clear();
        try (BufferedReader br=new BufferedReader(new FileReader(ruta))) {
            String l;
            br.readLine();
            while ((l=br.readLine())!=null) {
                String[] d=l.split(",");
                if (d.length!=6) {
                    continue;
                }
                Movimiento m=new Movimiento(
                    d[0],
                    Double.parseDouble(d[1]),
                    Integer.parseInt(d[2]),
                    Integer.parseInt(d[3]),
                    Integer.parseInt(d[4]),
                    Boolean.parseBoolean(d[5])
                );
                movimientos.add(m);
            }
            v.adv("Datos cargados correctamente");
        } catch (FileNotFoundException e) {
            v.err("Archivo no encontrado");
            try {
                File f=new File(ruta);
                File parent=f.getParentFile();
                if (parent!=null) {
                    parent.mkdirs();
                }
                try (FileWriter fw=new FileWriter(f)) {
                    fw.write("concepto,monto,dia,mes,ano,greso\n");
                }
                v.adv("Archivo creado correctamente");
            } catch (IOException ex) {
                v.err("No se pudo crear "+ruta);
            }
        } catch (IOException e) {
            v.err("Error leyendo archivo");
        } catch (NumberFormatException e) {
            v.err("Error en formato de datos");
        }
    }

    // controlador
    public void start() {
        uploadCSV();
        int opc;
        do {
            opc=v.showMenu();
            switch (opc) {
                case 1->showEstado();
                case 2->flowMovimiento();
                case 3->showIngresos();
                case 4->showEgresos();
                case 5->showHistorial();
                case 6->editMovimiento();
                case 7->searchMovimiento();
                default->v.errOpcion();
            }
        } while (opc!=0);
    }

    // movimientos
    public void flowMovimiento() {
        int opc=v.regMovimiento();
        switch (opc) {
            case 1, 2->createMovimiento(opc==1);
            case 0->{}
            default->v.errOpcion();
        }
    }

    public void createMovimiento(boolean greso) {
        v.division();
        String concepto=v.askConcepto();
        double monto=v.askMonto();
        int dia=v.askDia();
        int mes=v.askMes();
        int ano=v.askAno();
        if (newMovimiento(concepto, monto, dia, mes, ano, greso)) {
            v.adv("Movimiento registrado correctamente");
            v.intro();
            return;
        }
        v.err("Error en la creación del movimiento");
        v.intro();
    }

    public boolean newMovimiento(String concepto, double monto, int dia, int mes, int ano, boolean greso) {
        if (!validateFecha(dia, mes, ano)) return false;
        if (!validateMonto(monto)) return false;
        return confirmMovimiento(concepto, monto, dia, mes, ano, greso);
    }

    public boolean confirmMovimiento(String concepto, double monto, int dia, int mes, int ano, boolean greso) {
        switch (v.showConfirmacion(concepto, monto, dia, mes, ano)) {
            case 1 -> {newMovimiento(v.askConcepto(), monto, dia, mes, ano, greso); return false;}
            case 2 -> {newMovimiento(concepto, v.askMonto(), dia, mes, ano, greso); return false;}
            case 3 -> {newMovimiento(concepto, monto, v.askDia(), mes, ano, greso); return false;}
            case 4 -> {newMovimiento(concepto, monto, dia, v.askMes(), ano, greso); return false;}
            case 5 -> {newMovimiento(concepto, monto, dia, mes, v.askAno(), greso); return false;}
            case 6 -> {
                Movimiento m=new Movimiento(concepto, monto, dia, mes, ano, greso);
                movimientos.add(m);
                appendMovimiento(m);
                return true;
            }
            case 0->{v.err("Movimiento cancelado"); v.intro(); return false;}
            default->{v.errOpcion(); return false;}
        }
    }

    public void appendMovimiento(Movimiento m) {
        File f=new File(ruta);
        boolean header=!f.exists()||f.length()==0;
        try {
            File parent=f.getParentFile();
            if (parent!=null) {
                parent.mkdirs();
            }
            try (FileWriter fw=new FileWriter(f, true)) {
                if (header) {
                    fw.write("concepto,monto,dia,mes,ano,greso\n");
                }
                fw.write(
                    m.getConcepto()+","+
                    m.getMonto()+","+
                    m.getDia()+","+
                    m.getMes()+","+
                    m.getAno()+","+
                    m.getGreso()+"\n"
                );
            }
        } catch (IOException e) {
            v.err("Error guardando movimiento");
        }
    }

    // validaciones
    private boolean validateFecha(int dia, int mes, int ano) {
        try {
            LocalDate.of(ano, mes, dia);
            return true;
        } catch (DateTimeException e) {
            v.err("Ingresa una fecha válida");
            return false;
        }
    }

    public boolean validateMonto(double monto) {
        if (monto>0) {
            return true;
        }
        v.err("Ingresa un monto válido");
        return false;
    }

    // cálculos
    public double calcSaldo() {
        double total=0;
        for (Movimiento m:movimientos) {
            if (m.getGreso()) {
                total+=m.getMonto();
            } else {
                total-=m.getMonto();
            }
        }
        return total;
    }

    public double calcIngresos() {
        double ingresos=0;
        for (Movimiento m:movimientos) {
            if (m.getGreso()) {
                ingresos+=m.getMonto();
            }
        }
        return ingresos;
    }

    public double calcEgresos() {
        double egresos=0;
        for (Movimiento m:movimientos) {
            if (!m.getGreso()) {
                egresos+=m.getMonto();
            }
        }
        return egresos;
    }

    // mostrar cuentas
    public String showMovimiento(Movimiento m) {
        String concepto=m.getConcepto().length()>35?m.getConcepto().substring(0, 35)+"...":m.getConcepto();
        return String.format("%-35s | %8.2f | %10s", 
            concepto,
            m.getMonto(),
            m.getFecha()
        );
    }

    public void showExtMovimiento(Movimiento m) {
        v.division();
        v.header(m.getConcepto());
        v.msg("Monto: s/"+m.getMonto()+" "+(m.getGreso()?"[Ingreso]":"[Egreso]"));
        v.msg("["+m.getFecha()+"]");
    }

    public void showHistorialForEach(int tipo) {
        for (int i=0; i<movimientos.size(); i++) {
            switch (tipo) {
                case 1 -> {
                    if (movimientos.get(i).getGreso()) {
                        showMovimientoFormat(i);
                    }
                }
                case 2 -> {
                    if (!movimientos.get(i).getGreso()) {           
                        showMovimientoFormat(i);
                    }
                }
                case 3 -> { 
                        showMovimientoFormat(i);
                }
                default -> v.err("Mala tuya");
            }
        }
    }
    
    public void showMovimientoFormat(int i) {
        int id=i+1;
        if (id<10) {
            v.msg(" "+id+" | "+showMovimiento(movimientos.get(i)));
        } else {
            v.msg(id+" | "+showMovimiento(movimientos.get(i)));
        }
    }

    public void showHistorial() {
        v.division();
        if (movimientos.isEmpty()) {
            v.adv("No hay movimientos registrados");
        } else {
            v.tit("Historial de movimientos");
            showHistorialForEach(3);
            showEstado();
        }
        v.intro();
    }

    public void showEstado() {
        v.division();
        showTotalIngresos();
        showTotalEgresos();
        showSaldo();
        v.intro();
    }
    
    public void showIngresos() {
        v.division();
        v.intro();
        v.tit("Ingresos");
        showHistorialForEach(1);
        showTotalIngresos();
    }

    public void showTotalIngresos() {
        v.adv("Total Ingresos: "+String.format("s/%.2f", calcIngresos()));
    }
    
    public void showEgresos() {
        v.division();
        v.intro();
        v.tit("Egresos");
        showHistorialForEach(2);
        showTotalEgresos();
    }

    public void showTotalEgresos() {
        v.adv("Total Egresos: "+String.format("s/%.2f", calcEgresos()));
    }
    
    public void showSaldo() {
        v.adv("Saldo en Cuenta: "+String.format("s/%.2f", calcIngresos()-calcEgresos()));
    }
    
    // editar movimiento
    public void editMovimiento() {
        Movimiento m=targetMovimiento();
        showExtMovimiento(m);
        int opc=v.showMenuEdicion();
        do { 
            switch (opc) {
                case 1 -> {
                    v.msg("Actual: "+m.getConcepto());
                    m.setConcepto(v.askConcepto());
                }
                case 2 -> {
                    v.msg("Actual: "+m.getMonto());
                    m.setMonto(v.askMonto());
                }
                case 3 -> {
                    v.msg("Actual: "+m.getDia());
                    m.setDia(v.askDia());
                }
                case 4 -> {
                    v.msg("Actual: "+m.getMes());
                    m.setMes(v.askMes());
                }
                case 5 -> {
                    v.msg("Actual: "+m.getAno());
                    m.setAno(v.askAno());
                }
                default -> v.opc();
            }
        } while (opc!=0);
    }

    // búsqueda
    public Movimiento targetMovimiento() {
        return movimientos.get(v.showBusqueda()-1);
    }
    
    public void searchMovimiento() {
        showExtMovimiento(targetMovimiento());
    }
}