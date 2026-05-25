import java.util.*;

public class Jogador {
    private String nome;
    private List<Carta> mao;

    public Jogador(String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
    }

    public void receberCarta(Carta carta) {
        mao.add(carta);
    }

    public void mostrarMao() {
        for (int i = 0; i < mao.size(); i++) {
            System.out.println(i + ": " + mao.get(i));
        }
    }

    public Carta jogarCarta(int indice) {
        return mao.remove(indice);
    }

    public String getNome() {
        return nome;
    }
    public Carta jogarCartaMaisFraca() {
        int indiceMenor = 0;
        for (int i = 1; i < mao.size(); i++) {
            if (mao.get(i).getForca() < mao.get(indiceMenor).getForca()) {
                indiceMenor = i;
            }
        }
        return mao.remove(indiceMenor);
    }

    public Carta jogarCartaMaisForte() {
        int indiceMaior = 0;
        for (int i = 1; i < mao.size(); i++) {
            if (mao.get(i).getForca() > mao.get(indiceMaior).getForca()) {
                indiceMaior = i;
            }
        }
        return mao.remove(indiceMaior);
    }

}
