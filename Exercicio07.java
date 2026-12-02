package lista05;

import java.util.*;

public class Exercicio07 {
    public static void main(String[] args) {
        Queue<String> chamados = new ArrayDeque<>();
        chamados.add("Impressora");
        chamados.add("Monitor");
        chamados.add("Teclado");
        System.out.println(chamados.poll());
        System.out.println(chamados);
    }
}
