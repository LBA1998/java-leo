package guiValidador;
import logicaValidador.LogicaValidador;

import java.util.Scanner;

public class GuiValidador {

    Scanner sc = new Scanner(System.in);
    LogicaValidador validador = new LogicaValidador();
    String pass = "";

    public GuiValidador() {
    }

    public void start() {
        // Mostrar mensaje de bienvenida
        System.out.println("========================================");
        System.out.println("  Bienvenido al Validador de Contraseñas");
        System.out.println("========================================");

        // Recibir la constraseña
        System.out.println("Por favor, introduce tu contraseña:");
        System.out.print("=> ");
        pass = sc.nextLine();

        // Validar constraseña y recibir output validador
        int resultadoValidacion = validador(pass);

        //Mostrar resultado
        mostrarResultado(resultadoValidacion);


    }

    // Bucle resultado negativo
    private void solicitarDeNuevo() {
        // mostrar cartel de reintroducir constraseña
        System.out.println("=============================================");
        System.out.println("Por favor, vuelve a introducir tu contraseña:");
        System.out.print("  => ");
        pass = sc.nextLine();
        // Validar de nuevo
        int nuevoResultadoValidacion = validador(pass);
        // Mostrar datos de nuevo
        mostrarResultado(nuevoResultadoValidacion);
    }

    //Validador de constraseña
    private int validador(String pass) {
        return validador.validador(pass);
    }

    // Mostrar resultado
    private void mostrarResultado(int resultadoValidador) {
        switch (resultadoValidador) {
            case 1 -> {
                System.out.println("NO puedes introducir un parametro NULL");
                solicitarDeNuevo();
            }
            case 2 -> {
                System.out.println("NO puedes introducir un ESPACIOS ni TABULACIONES");
                solicitarDeNuevo();
            }
            case 3 -> {
                System.out.println("NO has introducido ningun caracter en MAYUSCULAS");
                solicitarDeNuevo();
            }
            case 4 -> {
                System.out.println("NO has introducido ningun caracter en MINUSCULAS");
                solicitarDeNuevo();
            }
            case 5 -> {
                System.out.println("NO has introducido ningun NUMERO");
                solicitarDeNuevo();
            }
            case 6 -> {
                System.out.println("NO has introducido ningun caracter ESPECIAL");
                solicitarDeNuevo();
            }
            case 7 -> {
                System.out.println("Has introducido una constraseña demasiado CORTA o LARGA (minimo 8 caracteres maximo 12)");
                solicitarDeNuevo();
            }
            default -> {
                System.out.println("MUY BIEN, CONTRASEÑA VALIDA!");
                sc.close();
            }
        }
    }
}
