package asisfit;

import java.time.LocalDate; /*
nos permite obtener la fecha actual y calcular la fecha del proximo pago*/
import java.time.format.DateTimeFormatter; /*establece la estetica de como queremos
mostrar las fechas*/

public class Usuario {

    /* Atributos, concepto encapsulamiento para evitar ser
    modificadas directamente por otras clases*/
    private String nombre;
    private String genero;
    private String fechaNacimiento;

    private String unidadPeso;
    private String unidadMedida;

    private double peso;
    private double estatura;

    private int objetivo;
    private int experiencia;
    private int preferencia;
    private int frecuencia;

    private String tipoSuscripcion;
    private double precioSuscripcion;

    private LocalDate fechaRegistro;
    private LocalDate fechaProximoPago;

    // Constructor, inicializa los datos 
    /*this hace referencia al atributo y 
    diferencia del parametro que recibe el constructor*/
    public Usuario(String nombre, String genero,
            String fechaNacimiento, String unidadPeso,
            String unidadMedida, double peso, double estatura,
            int objetivo, int experiencia, int preferencia,
            int frecuencia, String tipoSuscripcion,
            double precioSuscripcion, LocalDate fechaRegistro) {

        this.nombre = nombre;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
        this.unidadPeso = unidadPeso;
        this.unidadMedida = unidadMedida;
        this.peso = peso;
        this.estatura = estatura;
        this.objetivo = objetivo;
        this.experiencia = experiencia;
        this.preferencia = preferencia;
        this.frecuencia = frecuencia;
        this.tipoSuscripcion = tipoSuscripcion;
        this.precioSuscripcion = precioSuscripcion;
        this.fechaRegistro = fechaRegistro;

        // Calcular proximo pago
        this.fechaProximoPago = fechaRegistro.plusMonths(1);
    }

    // Getters, para que otras clases puedan acceder a estos atributos
    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getUnidadPeso() {
        return unidadPeso;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public double getPeso() {
        return peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public int getObjetivo() {
        return objetivo;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public int getPreferencia() {
        return preferencia;
    }

    public int getFrecuencia() {
        return frecuencia;
    }

    public String getTipoSuscripcion() {
        return tipoSuscripcion;
    }

    public double getPrecioSuscripcion() {
        return precioSuscripcion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaProximoPago() {
        return fechaProximoPago;
    }

    // Setters, necesitamos modificar estos atributos
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    // Metodo para mostrar perfil
    public void mostrarPerfil() throws InterruptedException { //por el thread.sleep

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy"); //estetica de la fecha

        System.out.println("\n======= PERFIL ASISFIT =======");

        System.out.println("Nombre: " + nombre);
        System.out.println("Genero: " + genero);
        System.out.println("Fecha de nacimiento: " + fechaNacimiento);

        System.out.println("Peso: " + peso + " " + unidadPeso);
        System.out.println("Estatura: " + estatura + " " + unidadMedida);
        Thread.sleep(3000);

        System.out.println("\nINFORMACION DE ENTRENAMIENTO:");

        System.out.println("Objetivo: ");

        switch (objetivo) { //evalua el obejtivo seleccionado por el usuario
            case 1:
                System.out.println("Construir musculo");
                break;
            case 2:
                System.out.println("Ganar fuerza");
                break;
            case 3:
                System.out.println("Perder grasa");
                break;
        }

        System.out.println("Experiencia: "); //evalua la experiencia seleccionada por el ususario

        switch (experiencia) {
            case 1:
                System.out.println("Principiante");
                break;
            case 2:
                System.out.println("Intermedio");
                break;
            case 3:
                System.out.println("Avanzado");
                break;
        }
//imprime el resumen de los datos seleccionados por el usuario 
        System.out.println("Frecuencia: " + frecuencia + " dias por semana"); 
        Thread.sleep(3000);
        System.out.println("\nINFORMACION DE SUSCRIPCION:");

        System.out.println("Plan: " + tipoSuscripcion);
        System.out.println("Precio mensual: L " + precioSuscripcion);

        System.out.println("Fecha de registro: "
                + fechaRegistro.format(formato)); //toma la fecha de registro almacenada y copia el formato para asignarsela a la siguiente

        System.out.println("Proximo pago: "
                + fechaProximoPago.format(formato));

        System.out.println("==============================");
    }
}
