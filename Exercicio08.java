package lista05;

import java.util.*;

public class Exercicio08 {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(2, 4, 6);
        Iterator<Integer> leitor = numeros.iterator();
        while (leitor.hasNext()) {
            System.out.println(leitor.next());
        }
    }
}
