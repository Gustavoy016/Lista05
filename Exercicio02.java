package lista05;

import java.util.*;

public class Exercicio02 {
    public static void main(String[] args) {
        String[] valores = {"123", "abc"};
        for (String texto : valores) {
            try {
                int numero = Integer.parseInt(texto);
                System.out.println(numero);
            } catch (NumberFormatException erro) {
                System.out.println(texto + " não é um inteiro.");
            }
        }
    }
}
