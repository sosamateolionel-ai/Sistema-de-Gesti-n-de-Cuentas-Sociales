# Sistema de Gestión de Cuentas Sociales

## Descripción
Este proyecto consiste en un sistema de gestión de cuentas de una red social desarrollado en Java. Permite representar distintos tipos de cuentas, realizar publicaciones, seguir a otros usuarios, administrar perfiles corporativos y calcular métricas de alcance e ingresos publicitarios.

El programa utiliza herencia y polimorfismo para implementar comportamientos específicos según el tipo de cuenta.

## Funcionamiento del programa

El sistema contempla tres tipos de cuentas:

- **CuentaSocial:** representa una cuenta personal. Permite publicar contenido, seguir a otros usuarios y calcular el alcance orgánico estimado.
- **CuentaCreador:** hereda de `CuentaSocial`. Calcula un alcance mayor y genera visualizaciones e ingresos publicitarios por cada publicación.
- **CuentaCorporativa:** hereda de `CuentaSocial`. Permite agregar administradores hasta alcanzar un límite establecido y calcula el alcance según la cantidad de administradores.

### Interacciones principales

1. Se crean tres cuentas: personal, creador de contenido y corporativa.
2. La cuenta personal comienza a seguir a las otras dos cuentas.
3. El creador realiza dos publicaciones y acumula visualizaciones e ingresos publicitarios.
4. La cuenta corporativa intenta agregar tres administradores, pero su límite es de dos.
5. La empresa realiza una publicación.
6. Se muestran las métricas de todas las cuentas.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `CuentaSocial` | Define los atributos y comportamientos generales de una cuenta. |
| `CuentaCreador` | Gestiona visualizaciones e ingresos por publicidad. |
| `CuentaCorporativa` | Administra usuarios gestores y el sitio web de la empresa. |
| `Main` | Crea las cuentas, ejecuta las interacciones y muestra los resultados. |

## Conceptos de programación aplicados

- **Herencia:** `CuentaCreador` y `CuentaCorporativa` extienden la clase `CuentaSocial`.
- **Encapsulamiento:** se utilizan atributos privados, protegidos y métodos públicos para organizar el acceso a los datos.
- **Polimorfismo:** se sobrescriben métodos como `getTipo()`, `calcularAlcance()` y `mostrarMetricas()`.
- **Sobrescritura de métodos (`@Override`):** cada tipo de cuenta adapta determinados comportamientos.
- **Clases y métodos:** se organizan las funcionalidades en diferentes clases.
- **Colecciones:** se utiliza `ArrayList` para almacenar administradores.
- **Arreglos y ciclos:** se recorre un arreglo de cuentas para mostrar sus métricas.
- **Fecha:** se utiliza `LocalDate` para registrar la fecha de alta de cada cuenta.

## Cálculos del sistema

Las tasas de alcance utilizadas son:

- Cuenta personal: 10% de los seguidores.
- Cuenta creador: 35% de los seguidores.
- Cuenta corporativa: 8% inicial, más un 2% por cada administrador.

El creador también calcula sus ingresos publicitarios utilizando un CPM de US$2,50 por cada 1.000 visualizaciones.

## Datos de prueba

| Cuenta | Usuario | Seguidores iniciales |
|---|---|---:|
| Personal | martin_92 | 150 |
| Creador | laura_codea | 12.000 |
| Corporativa | tiendaandes | 8.000 |

La cuenta corporativa tiene un límite de dos administradores y se intenta registrar a tres personas para comprobar el funcionamiento de esa restricción.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- API de fechas: `java.time.LocalDate`.
- Colecciones: `java.util.ArrayList` y `java.util.List`.

## Ejecución

<img width="694" height="789" alt="image" src="https://github.com/user-attachments/assets/d88c4fb5-5b4f-423b-9394-e6167d836c39" />

## Resultado esperado

El programa muestra:

- Las cuentas que comienzan a seguirse.
- Las publicaciones realizadas por el creador y la empresa.
- Las visualizaciones e ingresos publicitarios del creador.
- La aceptación de los dos primeros administradores y el rechazo del tercero.
- Las métricas finales de cada cuenta, incluyendo seguidores, usuarios seguidos, publicaciones y alcance estimado.

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema que utiliza herencia, encapsulamiento y polimorfismo para representar diferentes tipos de cuentas sociales y sus comportamientos específicos.

## Estructura del proyecto

```text
SistemaCuentasSociales/
├── src/
│   ├── CuentaSocial.java
│   ├── CuentaCreador.java
│   ├── CuentaCorporativa.java
│   └── Main.java
└── README.md
```

## Capturas de pantalla

Agregar capturas de pantalla de la ejecución del programa en IntelliJ IDEA, mostrando las interacciones y las métricas finales en la consola.

**Nombre sugerido para el repositorio:** `sistema-gestion-cuentas-sociales`
