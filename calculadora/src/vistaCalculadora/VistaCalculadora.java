package vistaCalculadora;
import logica.Calculadora;

import java.util.Scanner;

public class VistaCalculadora {

    Scanner sc = new Scanner(System.in);
    Calculadora calc;
    boolean encendido = true;
    int idMesa = 0;
    int comensales = 0;
    double precioTotal = 0.0;

    public VistaCalculadora() {
        gui();
    }

    public void gui() {
        while(encendido) {
            System.out.println("***************************");
            System.out.println("*  ¡BUENOS DÍAS!           *");
            System.out.println("*  Calculadora de Propinas *");
            System.out.println("***************************");
            System.out.print("\n");

            solicitarDatos();
            menu();

            sc.close();

            continue;

        }
    }



    public void solicitarDatos() {
        System.out.print("Por favor, introduzca el ID de la mesa: ");
        idMesa = Integer.parseInt(sc.nextLine());
        System.out.print("Por favor, introduzca el numero de comensales: ");
        comensales = Integer.parseInt(sc.nextLine());
        System.out.print("Por favor, introduzca el precio total: ");
        precioTotal = Double.parseDouble(sc.nextLine());
        calc = new Calculadora(idMesa, comensales,precioTotal);
        System.out.print("\n");
    }

    public void menu() {
        int opcion;
        System.out.println("***************************");
        System.out.println("*          MENÚ           *");
        System.out.println("***************************");
        System.out.println("* 1. Calcular propina     *");
        System.out.println("* 2. Dividir entre        *");
        System.out.println("*    comensales           *");
        System.out.println("* 0. Para salir           *");
        System.out.println("***************************");
        System.out.print("Elige una opción: ");
        opcion = Integer.parseInt(sc.nextLine());

        System.out.print("\n");

        if (opcion == 1) {
            Double propina = calc.getPropina();
            System.out.printf("Propina: %.2f €%n", propina);
            System.out.print("\n");
            menu();
        } else if (opcion == 2) {
            Double porComensal = calc.getDivision();
            System.out.printf("%.2f € por comensal%n", porComensal);
            System.out.print("\n");
            menu();

        } else if (opcion == 0) {
            System.out.println("Saliendo...");
            encendido = false;
        } else {
            System.out.println("Introduce un numero valido: 1 , 2 , 0.");
            menu();
        }

    }


}
