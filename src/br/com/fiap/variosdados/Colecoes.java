package br.com.fiap.variosdados;

import java.util.ArrayList;
import java.util.List;

public class Colecoes {

    public static void main(String[] args) {

        List<String> frutas = new ArrayList<>();

        frutas.add("Banana");
        frutas.add("Pêra");
        frutas.add("Uva");

        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        System.out.println("++++++++++++++++++++++");

        frutas.add("Jaca");
        frutas.add("Morango");

        for (String fruta : frutas) {
            System.out.println(fruta);
        }
        System.out.println("++++++++++++++++++++++");
        System.out.println(frutas.getLast());
        System.out.println(frutas.contains("jaca"));

        frutas.remove("Jaca");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        System.out.println(frutas.get(9));

    }
}
