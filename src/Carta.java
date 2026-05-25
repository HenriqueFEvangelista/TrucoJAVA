public class Carta {
    private String nome; // "4", "5", "A", etc.
    private String naipe; // "Copas", "Espadas", etc.
    private int forca; // Força relativa para comparação

    public Carta(String nome, String naipe, int forca) {
        this.nome = nome;
        this.naipe = naipe;
        this.forca = forca;
    }

    public int getForca() {
        return forca;
    }

    public String toString() {
        return nome + " de " + naipe;
    }
}
