package ClasePadre;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CuentaSocial {
    private static final double TASA_ALCANCE_BASE = 0.10; // 10% de los seguidores

    protected String username;
    protected String email;
    protected int seguidores;
    protected int siguiendo;
    protected int publicaciones;
    protected LocalDate fechaAlta;

    public CuentaSocial(String username, String email, int seguidores, LocalDate fechaAlta) {
        this.username = username;
        this.email = email;
        this.seguidores = seguidores;
        this.fechaAlta = fechaAlta;
        this.siguiendo = 0;
        this.publicaciones = 0;
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public int getSeguidores() { return seguidores; }

    public String getTipo() { return "PERSONAL"; }

    public void publicar(String contenido) {
        publicaciones++;
        System.out.println("@" + username + " publicó: \"" + contenido + "\"");
    }

    public void seguir(CuentaSocial otra) {
        if (otra == this) {
            System.out.println("@" + username + ": no puede seguirse a sí mismo.");
            return;
        }
        siguiendo++;
        otra.seguidores++;
        System.out.println("@" + username + " ahora sigue a @" + otra.username + ".");
    }

    // Regla general: alcance orgánico proporcional a los seguidores
    public double calcularAlcance() {
        return seguidores * TASA_ALCANCE_BASE;
    }

    public void mostrarMetricas() {
        System.out.println("--- [" + getTipo() + "] @" + username + " ---");
        System.out.println("Email: " + email);
        System.out.println("Alta: " + fechaAlta.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Seguidores: " + seguidores + " | Siguiendo: " + siguiendo +
                " | Publicaciones: " + publicaciones);
        System.out.println("Alcance estimado por publicación: " + String.format("%.2f", calcularAlcance()));
    }
}