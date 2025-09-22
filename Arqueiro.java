package Projeto.RPG.modelo.Personagem;

public class Arqueiro extends Personagem {
    private int agilidade;

    public Arqueiro(String nome, int vida, int ataque, int agilidade) {
        super(nome, vida, ataque);
        this.agilidade = agilidade;
    }

    @Override
    public void atacar(Personagem alvo) {
        int dano = getAtaque() + (agilidade / 2);
        System.out.println(getNome() + " dispara flecha em " + alvo.getNome() + " causando " + dano + " de dano rápido!");
        alvo.setVida(alvo.getVida() - dano);
    }

    public int getAgilidade() {
        return agilidade;
    }

    @Override
    public String toString() {
        return super.toString() + " [Agilidade: " + agilidade + "]";
    }
}