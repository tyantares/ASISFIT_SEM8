package asisfit;

public class Entrenamiento { //en esta clase tenemos las rutinas y ejercicios

    // Metodo para recomendar rutinas
    public void recomendarRutina(Usuario usuario) throws InterruptedException { //el metodo recibe un objeto de tipo usuario como parametro

        System.out.println("\n======= RUTINA ASISFIT =======");
        System.out.println("Usuario: " + usuario.getNombre()); //utiliza los getter para obtener esta información de la clase usuario

        // Evalua el objetivo seleccionado por el usuario 
        System.out.println("\nOBJETIVO:");

        switch (usuario.getObjetivo()) {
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
        Thread.sleep(3000);
       // Evalua el nivel de experiencia seleccionado por el usuario 
        System.out.println("\nNIVEL DE EXPERIENCIA:");

        switch (usuario.getExperiencia()) {
            case 1:
                System.out.println("Principiante");
                System.out.println("Ejercicios basicos");
                break;
            case 2:
                System.out.println("Intermedio");
                System.out.println("Ejercicios de dificultad moderada");
                break;
            case 3:
                System.out.println("Avanzado");
                System.out.println("Ejercicios de mayor exigencia");
                break;
        }
        Thread.sleep(3000);
        // evalua la rutina segun la frecuencia escogida por el usuario 
        System.out.println("\nDISTRIBUCION SEMANAL:");

        switch (usuario.getFrecuencia()) {

            case 2:
                System.out.println("\nLunes: Entrenamiento A");
                mostrarEntrenamientoA(usuario.getExperiencia()); //muestra el entrenamiento A

                System.out.println("\nJueves: Entrenamiento B"); //muestra el entrenamiento B
                mostrarEntrenamientoB(usuario.getExperiencia());
                break;

            case 3:
                System.out.println("\nLunes: Entrenamiento A");
                mostrarEntrenamientoA(usuario.getExperiencia());
                Thread.sleep(3000);

                System.out.println("\nMiercoles: Entrenamiento B");
                mostrarEntrenamientoB(usuario.getExperiencia());
                Thread.sleep(3000);

                System.out.println("\nViernes: Entrenamiento A");
                mostrarEntrenamientoA(usuario.getExperiencia());
                break;

            case 4:
                System.out.println("\nLunes: Tren superior"); 
                System.out.println("Martes: Tren inferior");
                System.out.println("Jueves: Tren superior");
                System.out.println("Viernes: Tren inferior");
                break;

            case 5:
                System.out.println("\nLunes: Pecho y triceps");
                System.out.println("Martes: Espalda y biceps");
                System.out.println("Miercoles: Piernas");
                System.out.println("Jueves: Hombros y abdomen");
                System.out.println("Viernes: Cuerpo completo");
                break;
        }

        System.out.println("\n============================");
        Thread.sleep(3000);
    }

    // Metodo para mostrar entrenamiento A
    public void mostrarEntrenamientoA(int experiencia) throws InterruptedException {

        System.out.println("\n--- ENTRENAMIENTO A ---");

        switch (experiencia) {

            case 1:
                System.out.println("Sentadillas - 2 series de 10");
                System.out.println("Press de banca - 2 series de 10");
                System.out.println("Remo - 2 series de 10");
                System.out.println("Curl de biceps - 2 series de 10");
                System.out.println("Plancha - 2 series de 15 segundos");
                break;

            case 2:
                System.out.println("Sentadillas - 3 series de 12");
                System.out.println("Press de banca - 3 series de 10");
                System.out.println("Remo - 3 series de 12");
                System.out.println("Curl de biceps - 3 series de 12");
                System.out.println("Plancha - 3 series de 20 segundos");
                break;

            case 3:
                System.out.println("Sentadillas - 4 series de 12");
                System.out.println("Press de banca - 4 series de 10");
                System.out.println("Remo - 4 series de 12");
                System.out.println("Curl de biceps - 4 series de 12");
                System.out.println("Plancha - 3 series de 40 segundos");
                break;
         
        }
        Thread.sleep(3000);
    }

    // Metodo para mostrar entrenamiento B
    public void mostrarEntrenamientoB(int experiencia) { 

        System.out.println("\n--- ENTRENAMIENTO B ---");

        switch (experiencia) {

            case 1:
                System.out.println("Prensa de piernas - 2 series de 10");
                System.out.println("Aperturas con mancuernas - 2 series de 10");
                System.out.println("Polea al pecho - 2 series de 10");
                System.out.println("Extension de triceps - 2 series de 10");
                System.out.println("Crunch abdominal - 2 series de 10");
                break;

            case 2:
                System.out.println("Prensa de piernas - 3 series de 12");
                System.out.println("Aperturas con mancuernas - 3 series de 12");
                System.out.println("Polea al pecho - 3 series de 10");
                System.out.println("Extension de triceps - 2 series de 12");
                System.out.println("Crunch abdominal - 3 series de 15");
                break;

            case 3:
                System.out.println("Prensa de piernas - 4 series de 12");
                System.out.println("Aperturas con mancuernas - 4 series de 12");
                System.out.println("Polea al pecho - 4 series de 10");
                System.out.println("Extension de triceps - 3 series de 12");
                System.out.println("Crunch abdominal - 4 series de 15");
                break;
        }
    }

    /*Catalogo para los usuarios que quieren crear sus propios entrenamientos 
    solo les da una recomedación de que ejercicios hay para el aerea que quieran trabajar
    */
    public void mostrarEjercicios() {

        System.out.println("\n======= EJERCICIOS ASISFIT =======");

        System.out.println("\nPECHO:");
        System.out.println("- Press de banca");
        System.out.println("- Aperturas con mancuernas");
        System.out.println("- Flexiones");

        System.out.println("\nESPALDA:");
        System.out.println("- Remo");
        System.out.println("- Polea al pecho");

        System.out.println("\nPIERNAS:");
        System.out.println("- Sentadillas");
        System.out.println("- Prensa de piernas");
        System.out.println("- Extension de cuadriceps");

        System.out.println("\nBRAZOS:");
        System.out.println("- Curl de biceps");
        System.out.println("- Extension de triceps");

        System.out.println("\nABDOMEN:");
        System.out.println("- Plancha");
        System.out.println("- Crunch abdominal");

        System.out.println("===============================");
    }
}

