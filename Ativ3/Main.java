package Ativ3;

import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();

        nomes.add("Patricio");
        nomes.add("Bruno");
        nomes.add("Carlos");
        nomes.add("Daniel");
        nomes.add("Eduarda");

        Random random = new Random();
        int indiceSorteado = random.nextInt(nomes.size());

        String nomeSorteado = nomes.get(indiceSorteado);

        System.out.println("Nome sorteado: " + nomeSorteado);
    }
}
