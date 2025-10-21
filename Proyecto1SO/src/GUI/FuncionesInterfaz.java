/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GUI;

import OBJECTS.Clock;

public class FuncionesInterfaz {

    private static final Bienvenida bienvenida = new Bienvenida(); 
    private static final Estadisticas estadisticas = new Estadisticas();
    private static Graficos graficos; // ⚠️ no instanciamos todavía
    private static Simulacion simulacion;
    private static Clock clock; // ⚠️ necesitamos el Clock

    public static void setClock(Clock clk) {
        clock = clk;
        graficos = new Graficos(clock); // instanciamos Graficos con Clock
    }

    public static Bienvenida getBienvenida() {
        return bienvenida;
    }
    
    public static void openBienvenida() {
        getBienvenida().setVisible(true);
    }

    public static Estadisticas getEstadisticas() {
        return estadisticas;
    }
    
    public static void openEstadisticas() {
        getEstadisticas().setVisible(true);
    }

    public static Graficos getGraficos() {
        return graficos;
    }
    
    public static void openGraficos() {
        if (graficos != null)
            graficos.setVisible(true);
    }

    public static Simulacion getSimulacion() {
        return simulacion;
    }

    public static void openSimulacion(int numCPUs) {
        simulacion = new Simulacion(numCPUs);
        simulacion.setVisible(true);
    }

    public static void VolverMenu() {
        if (simulacion != null)
            simulacion.setVisible(true);
        if (estadisticas != null)
            estadisticas.setVisible(false);
        if (graficos != null)
            graficos.setVisible(false);
    }
}
