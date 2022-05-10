package service;

import java.util.regex.Pattern;

public class IdentificadorService {

    public Boolean validaIdentificado(String identifier) {

        if (identifier.isBlank() || identifier.isEmpty())
            return false;

        if (identifier.length() <= 1 || identifier.length() > 6)
            return false;

        // valida primeiro caractere para uma letra, e os demais caracteres como numeros
        //String regexSoNumeros = "^([a-zA-Z][\\d]*)$";

        // valida primeiro caractere para uma letra, e os demais caracteres como
        // alfabeticos
        String regexAlfaNumericos = "^([a-zA-Z][a-zA-Z\\d]*)$";

        return Pattern.matches(regexAlfaNumericos, identifier);
    }

}
