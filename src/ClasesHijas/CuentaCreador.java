package ClasesHijas;

import ClasePadre.CuentaSocial;
import java.time.LocalDate;

public class CuentaCreador extends CuentaSocial {
    private static final double TASA_ALCANCE_CREADOR = 0.35; // el algoritmo recomienda su contenido
    private static final double CPM = 2.50; // US$ por cada 1000 visualizaciones

    private long visualizaciones;
    private double ingresosPublicidad;

    public CuentaCreador(String username, String email, int seguidores, LocalDate fechaAlta) {
        super(username, email, seguidores, fechaAlta);
        this.visualizaciones = 0;
        this.ingresosPublicidad = 0;
    }

    public long getVisualizaciones() { return visualizaciones; }
    public double getIngresosPublicidad() { return ingresosPublicidad; }

    @Override
    public String getTipo() { return "CREADOR"; }

    @Override
    public double calcularAlcance() {
        return seguidores * TASA_ALCANCE_CREADOR;
    }

    // Cada publicación genera visualizaciones y, con ellas, ingresos por publicidad
    @Override
    public void publicar(String contenido) {
        super.publicar(contenido);
        long vistas = (long) calcularAlcance();
        double ingreso = vistas / 1000.0 * CPM;
        visualizaciones += vistas;
        ingresosPublicidad += ingreso;
        System.out.println("   + " + vistas + " visualizaciones, + US$" +
                String.format("%.2f", ingreso) + " de publicidad.");
    }

    @Override
    public void mostrarMetricas() {
        super.mostrarMetricas();
        System.out.println("Visualizaciones totales: " + visualizaciones);
        System.out.println("Ingresos por publicidad: US$" + String.format("%.2f", ingresosPublicidad));
    }
}
