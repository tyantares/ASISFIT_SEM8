package asisfit;

import java.util.Scanner;
import java.time.LocalDate;/*
nos permite obtener la fecha actual*/

public class AsisFit {

    public static void main(String[] args) throws InterruptedException { //nuestro main

        Scanner entrada = new Scanner(System.in); 

        // declaramos nuestro arreglo con capacidad para almacenar tres usuarios
        Usuario[] usuarios = new Usuario[3];

        Entrenamiento entrenamiento = new Entrenamiento(); //creamos un objeto de la clase entrenamiento

        int registrados = 0; //inicializamos variables para el arreglo
        int opcion = 0;

        // repite nuestro menu mientras el usuario no seleccione la opcion 5
        while (opcion != 5) { 

            System.out.println("\n================================");
            System.out.println("             ASISFIT");
            System.out.println("    TU ASISTENTE DE ENTRENAMIENTO");
            System.out.println("================================");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Consultar perfiles");
            System.out.println("3. Obtener rutina recomendada");
            System.out.println("4. Consultar ejercicios");
            System.out.println("5. Salir");
            System.out.println("================================");

            System.out.print("Seleccione una opcion: ");
            opcion = leerOpcion(entrada, 1, 5); //1, 5 son los valores maximo o minimo permitido

            switch (opcion) { //switch que evalua la opción del menu 

                // REGISTRAR USUARIO
                case 1: { //registrar ususario

                    if (registrados < usuarios.length) { /*este if esta aquí porque solo podemos 
registrar 3 usuarios entonces evalua que no esten los 3*/

                        System.out.println("\n======= REGISTRO ASISFIT ======="); //solicitamos los atributos

                        System.out.print("Nombre de usuario: ");
                        String nombre = entrada.nextLine();

                        System.out.println("\nSeleccione su genero:");
                        System.out.println("1. Femenino");
                        System.out.println("2. Masculino");

                        int opcionGenero = leerOpcion(entrada, 1, 2);

                        String genero;

                        if (opcionGenero == 1) {
                            genero = "Femenino";
                        } else {
                            genero = "Masculino";
                        }

                        System.out.print("\nFecha de nacimiento: ");
                        String fecha = entrada.nextLine();

                        System.out.println("\n¿En que unidad te gustaria llevar tu peso?");
                        System.out.println("1. Kilogramos (kg)");
                        System.out.println("2. Libras (lb)");

                        int opcionPeso = leerOpcion(entrada, 1, 2);

                        String unidadPeso;

                        if (opcionPeso == 1) {
                            unidadPeso = "kg";
                        } else {
                            unidadPeso = "lb";
                        }

                        System.out.println("\n¿En que unidad te gustaria llevar tus medidas corporales?");
                        System.out.println("1. Centimetros (cm)");
                        System.out.println("2. Pulgadas (inches)");

                        int opcionMedida = leerOpcion(entrada, 1, 2);

                        String unidadMedida;

                        if (opcionMedida == 1) {
                            unidadMedida = "cm";
                        } else {
                            unidadMedida = "inches";
                        }

                        System.out.print("\nIngresa tu peso en " + unidadPeso + ": ");
                        double peso = entrada.nextDouble();
                        entrada.nextLine();

                        System.out.print("Ingresa tu estatura en " + unidadMedida + ": ");
                        double estatura = entrada.nextDouble();
                        entrada.nextLine();

                        System.out.println("\nSeleccione su objetivo:");
                        System.out.println("1. Construir musculo");
                        System.out.println("2. Ganar fuerza");
                        System.out.println("3. Perder grasa");

                        int objetivo = leerOpcion(entrada, 1, 3);

                        System.out.println("\nSeleccione su experiencia:");
                        System.out.println("1. Principiante (0 a 1 año)");
                        System.out.println("2. Intermedio (1 a 3 años)");
                        System.out.println("3. Avanzado (mas de 3 años)");

                        int experiencia = leerOpcion(entrada, 1, 3);

                        System.out.println("\nPreferencia de entrenamiento:");
                        System.out.println("1. Entrenamiento guiado");
                        System.out.println("2. Crear mis propios entrenamientos");

                        int preferencia = leerOpcion(entrada, 1, 2);

                        System.out.println("\n¿Con cuantos dias desea entrenar por semana?");
                        System.out.println("Seleccione de 2 a 5 dias:");

                        int frecuencia = leerOpcion(entrada, 2, 5);

                        // Seleccionar suscripcion
                        System.out.println("\n======= PLANES ASISFIT =======");
                        System.out.println("1. Basica - L 99 mensuales");
                        System.out.println("2. Media - L 149 mensuales");
                        System.out.println("3. Premium - L 199 mensuales");

                        int opcionSuscripcion = leerOpcion(entrada, 1, 3);

                        String tipoSuscripcion = "";
                        double precioSuscripcion = 0;

                        switch (opcionSuscripcion) { //switch que nos evalua la membresía seleccionada

                            case 1:
                                tipoSuscripcion = "Basica";
                                precioSuscripcion = 99;
                                break;

                            case 2:
                                tipoSuscripcion = "Media";
                                precioSuscripcion = 149;
                                break;

                            case 3:
                                tipoSuscripcion = "Premium";
                                precioSuscripcion = 199;
                                break;
                        }

                        // Obtener fecha de registro
                        LocalDate fechaRegistro = LocalDate.now();

                        // creamos un objeto para guardar el usuario en el arreglo
                        usuarios[registrados] = new Usuario(
                                nombre, genero, fecha,
                                unidadPeso, unidadMedida,
                                peso, estatura, objetivo,
                                experiencia, preferencia,
                                frecuencia, tipoSuscripcion,
                                precioSuscripcion, fechaRegistro
                        );

                        registrados = registrados + 1; //contador que nos añade añade un usuario al registro

                        System.out.println("\n¡REGISTRO COMPLETADO!");
                        System.out.println("Bienvenido a ASISFIT, " + nombre);
                        System.out.println("Suscripcion: " + tipoSuscripcion);
                        System.out.println("Precio mensual: L " + precioSuscripcion);
                        Thread.sleep(3000);
                   

                    } else {

                        System.out.println("\nYa se han registrado los tres perfiles."); //mensaje que nos tira cuando ya hay mas de 3 ususarios 
                        System.out.println("No es posible registrar mas usuarios.");
                    }

                    break;
                }

                // CONSULTAR PERFILES
                case 2: {

                    if (registrados == 0) { //evalua si hemos registrado algun usuario

                        System.out.println("\nPrimero debe registrar un usuario.");

                    } else {

                        System.out.println("\n======= PERFILES ASISFIT =======");

                        for (int i = 0; i < registrados; i++) {

                            System.out.println("\nPERFIL NUMERO " + (i + 1));

                            usuarios[i].mostrarPerfil();
                            Thread.sleep(3000);
                        }
                    }

                    break;
                }

                // OBTENER RUTINA
                case 3: {

                    if (registrados == 0) { //también evalua si hay usuarios ya registrados

                        System.out.println("\nPrimero debe registrar un usuario.");

                    } else {

                        System.out.println("\n======= SELECCIONAR PERFIL =======");

                        for (int i = 0; i < registrados; i++) { //este ciclo recorre nuestro arreglo para mostrar los perfiles registrados

                            System.out.println((i + 1) + ". " //se usa para que nuestros perfiles sean enumerados 
                                    + usuarios[i].getNombre());
                        }

                        System.out.print("\nSeleccione el perfil: ");

                        int perfilElegido = leerOpcion( //se declara la variable perfil elegido para obtener la posiscion del usuario en el arreglo
                                entrada, 1, registrados);

                        // esta variable guarda el objeto del usuario que seleccionamos en el arreglo
                        Usuario usuarioSeleccionado =
                                usuarios[perfilElegido - 1]; //- 1 porque el arreglo inicia en 0

                        if (usuarioSeleccionado.getPreferencia() == 1) { //evalua que preferencia de entrenamiento escogio el ususario
                            Thread.sleep(3000);
                            entrenamiento.recomendarRutina( //ejecuta recomendar rutina de la clase entrenamiento
                                    usuarioSeleccionado);

                        } else {

                            System.out.println("\nHas seleccionado crear tus propios entrenamientos.");
                            System.out.println("Consulta los ejercicios disponibles en ASISFIT."); //el mensaje que arroja cuando el usuario escogio crear su propia rutina
                        }
                    }

                    break;
                }

                // CONSULTAR EJERCICIOS, aquí solo llamamos el catalogo
                case 4:
                    Thread.sleep(3000);
                    entrenamiento.mostrarEjercicios(); //llamamos al metodo de clase entrenamiento
                    Thread.sleep(3000);
                    break;

                // SALIR, nos cierra el programita y nos tira un mensaje
                case 5:

                    System.out.println("\nGracias por utilizar ASISFIT.");
                    System.out.println("¡Hasta pronto!");
                    break;
            }
        }
    }

    // Metodo para validar las opciones numericas
    public static int leerOpcion( 
            Scanner entrada, int minimo, int maximo) { 

        int opcion = 0;
        boolean valido = false;

        while (valido == false) {

            if (entrada.hasNextInt()) {

                opcion = entrada.nextInt();
                entrada.nextLine();

                if (opcion >= minimo && opcion <= maximo) {

                    valido = true;

                } else {

                    System.out.println("\nOpcion no valida. Intente nuevamente.");
                    System.out.print("Seleccione una opcion: ");
                }

            } else {

                entrada.nextLine();
                
                System.out.println("\nOpcion no valida. Debe ingresar un numero.");
                System.out.print("Seleccione una opcion: ");
            }
        }

        return opcion;
    }
}
