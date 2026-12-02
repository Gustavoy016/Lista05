package lista05;

import java.util.*;

public class Exercicio06 {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque = new HashMap<>();
        estoque.put("Arroz", 10);
        estoque.put("Leite", 5);
        estoque.put("Pão", 20);
        System.out.println(estoque.get("Leite"));
    }
}
