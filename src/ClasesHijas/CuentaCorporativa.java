package ClasesHijas;

import ClasePadre.CuentaSocial;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CuentaCorporativa extends CuentaSocial {
    private static final double TASA_ALCANCE_BASE_CORP = 0.08; // alcance orgánico menor
    private static final double BONUS_POR_ADMINISTRADOR = 0.02; // más gestores, más contenido

    private int limiteAdministradores;
    private String sitioWeb;
    private List<String> administradores;

    public CuentaCorporativa(String username, String email, int seguidores, LocalDate fechaAlta,
                             int limiteAdministradores, String sitioWeb) {
        super(username, email, seguidores, fechaAlta);
        this.limiteAdministradores = limiteAdministradores;
        this.sitioWeb = sitioWeb;
        this.administradores = new ArrayList<>();
    }

    public String getSitioWeb() { return sitioWeb; }

    @Override
    public String getTipo() { return "CORPORATIVA"; }

    public boolean agregarAdministrador(String nombre) {
        if (administradores.size() >= limiteAdministradores) {
            System.out.println("@" + username + ": no se puede agregar a \"" + nombre +
                    "\", límite de " + limiteAdministradores + " administradores alcanzado.");
            return false;
        }
        administradores.add(nombre);
        System.out.println("@" + username + ": administrador \"" + nombre + "\" agregado (" +
                administradores.size() + "/" + limiteAdministradores + ").");
        return true;
    }

    @Override
    public double calcularAlcance() {
        double tasa = TASA_ALCANCE_BASE_CORP + BONUS_POR_ADMINISTRADOR * administradores.size();
        return seguidores * tasa;
    }

    @Override
    public void mostrarMetricas() {
        super.mostrarMetricas();
        System.out.println("Administradores (" + administradores.size() + "/" + limiteAdministradores +
                "): " + String.join(", ", administradores));
        System.out.println("Sitio web: " + sitioWeb);
    }
}
