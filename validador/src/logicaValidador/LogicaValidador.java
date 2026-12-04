package logicaValidador;

public class LogicaValidador {

    public LogicaValidador() {

    }

    public String validador(String pass) {
        // minimo 8 caracteres max 12
        // Al menos 1 letra mayus, 1 letra minus, 1 numero, 1 caracter especial
        // sin espacios en blanco
        // no estar vacia o null

        for (int i = 0; i<pass.length(); i++) {
            if (Character.isWhitespace(pass[i])) {
                System.out.println("tiene espacio en blanco");
            }
            else {
                System.out.println("no tiene espacio en blanco");
            }
        }

        return "ya tienes respuesta tt";

    }
}

// tengo que pasar un string a un array para comprobar cada CHAR
