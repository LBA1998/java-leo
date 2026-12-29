package logicaValidador;

public class LogicaValidador {

    public LogicaValidador() {

    }

    public int validador(String pass) {
        // minimo 8 caracteres max 12
        // Al menos 1 letra mayus, 1 letra minus, 1 numero, 1 caracter especial


        if (pass == null) {
            return 1; // null
        }

        if (isWhiteSpace(pass)) {
            return 2; // contiene espacios en blanco o tabulaciones
        }

        int characterValid = isCharacterValid(pass);

        // No hay mayus, no hay minus, no hay numero, no hay caracter especial.
        if(characterValid == 3 || characterValid == 4 || characterValid == 5 || characterValid == 6) {
            return characterValid;
        }

        if (pass.length() >= 8 && pass.length() <= 12) {
            return 0;
        }

        return 7; // no es lo suficientemente larga o es demasiado larga


    }

    private boolean isWhiteSpace(String pass) {
        char[] passArr = pass.toCharArray();

        for (int i=0; i< passArr.length; i++) {

            if (Character.isWhitespace(passArr[i])) {
                return true;
            }
            else {
                return false;
            }
        }
        return true;
    }

    private int isCharacterValid(String pass) {
        char[] passArr = pass.toCharArray();
        int isUpper = 0;
        int isLower = 0;
        int isNumber = 0;
        int isSpecial = 0;

        for (int i=0; i< passArr.length; i++) {
            if (Character.isUpperCase(passArr[i])) {
                isUpper++;
            }

            if (Character.isLowerCase(passArr[i])) {
                isLower++;
            }

            if (Character.isDigit(passArr[i])) {
                isNumber++;
            }

            if (!Character.isLetterOrDigit(passArr[i]) && !Character.isWhitespace(passArr[i])) {
                isSpecial++;
            }
        }

        if(isUpper==0) {
            return 3;
        } else if(isLower==0) {
            return 4;
        } else if(isNumber==0) {
            return 5;
        } else if(isSpecial == 0) {
            return 6;
        } else {
            return 0;
        }
    }


}
