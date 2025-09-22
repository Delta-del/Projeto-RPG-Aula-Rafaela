package Projeto.RPG.modelo.Personagem;


public class Personagem {
    private String nome;
    private int vida;
    private int ataque;

    public Personagem(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void atacar(Personagem alvo) {
        System.out.println(nome + " ataca " + alvo.getNome() + " causando " + ataque + " de dano.");
        alvo.setVida(alvo.getVida() - ataque);
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    @Override
    public String toString() {
        return nome + " [Vida: " + vida + ", Ataque: " + ataque + "]";
    }
}