import java.util.*;

public class Baralho {
    private List<Carta> cartas;

    public Baralho() {
        cartas = new ArrayList<>();
        String[] nomes = {"4", "5", "6", "7", "Q", "J", "K", "A", "2", "3"};
        String[] naipes = {"Copas", "Espadas", "Ouros", "Paus"};

        int forca = 1;
        for (String nome : nomes) {
            for (String naipe : naipes) {
                cartas.add(new Carta(nome, naipe, forca));
            }
            forca++;
        }

        Collections.shuffle(cartas); // embaralha
    }

    public Carta puxarCarta() {
        return cartas.remove(0); // retira a primeira carta
    }
}
