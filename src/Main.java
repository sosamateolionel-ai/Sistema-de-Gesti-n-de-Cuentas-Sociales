import ClasePadre.CuentaSocial;
import ClasesHijas.CuentaCorporativa;
import ClasesHijas.CuentaCreador;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CuentaSocial fan = new CuentaSocial("martin_92", "martin@mail.com", 150,
                LocalDate.of(2024, 1, 20));
        CuentaCreador creador = new CuentaCreador("laura_codea", "laura@mail.com", 12000,
                LocalDate.of(2023, 5, 14));
        CuentaCorporativa empresa = new CuentaCorporativa("tiendaandes", "contacto@tiendaandes.com", 8000,
                LocalDate.of(2022, 3, 1), 2,
                "https://www.tiendaandes.com.ar");

        System.out.println("=== INTERACCIONES ===");
        fan.seguir(creador);
        fan.seguir(empresa);

        creador.publicar("Tutorial de herencia en Java");
        creador.publicar("Q&A sobre programación orientada a objetos");

        empresa.agregarAdministrador("Ana");
        empresa.agregarAdministrador("Bruno");
        empresa.agregarAdministrador("Carla"); // supera el límite
        empresa.publicar("Nueva colección de invierno");

        System.out.println("\n=== MÉTRICAS ===\n");
        CuentaSocial[] cuentas = { fan, creador, empresa };
        for (CuentaSocial c : cuentas) {
            c.mostrarMetricas();
            System.out.println();
        }
    }
}