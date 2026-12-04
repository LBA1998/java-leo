package logica;

public class Calculadora {
    // Necesitamos recibir datos del usuario
    // Convertir esos datos en tipos que puedan calcularse
    // Hacer calculos aritmeticos y redondear
    // output: propina y division de la cuenta

    int idMesa;
    int comensales;
    double precioTotal;
    double porcentaje = 5.0;

    public Calculadora(int idMesa, int comensales, double precioTotal) {
        this.idMesa = idMesa;
        this.comensales = comensales;
        this.precioTotal = precioTotal;
    }

    public double getPropina() {
        // Sacar el porcentaje (5%) de el precioTotal
        return (precioTotal * porcentaje) / 100.0;
    }

    public double getDivision() {
        // Divide en partes iguales la cuenta
        return precioTotal / comensales;
    }

    // NO COLOCAMOS SETTERS Y GETTERS PORQUE NO QUEREMOS PODER
    // MODIFICAR LA INSTANCIA QUE CREEMOS (BUSCAMOS ALGO MUY BASICO)
}
