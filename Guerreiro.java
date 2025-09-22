package Projeto.RPG.modelo.Personagem;

public class Guerreiro extends Personagem {
    private int forca;

    public Guerreiro(String nome, int vida, int ataque, int forca) {
        super(nome, vida, ataque);
        this.forca = forca;
    }

    @Override
    public void atacar(Personagem alvo) {
        int dano = getAtaque() + forca;
        System.out.println(getNome() + " golpeia " + alvo.getNome() + " causando " + dano + " de dano com força!");
        alvo.setVida(alvo.getVida() - dano);
    }

    public int getForca() {
        return forca;
    }

    @Override
    public String toString() {
        return super.toString() + " [Força: " + forca + "]";
    }
}