package Projeto.RPG.modelo.Personagem;


public class Mago extends Personagem {
    private int mana;

    public Mago(String nome, int vida, int ataque, int mana) {
        super(nome, vida, ataque);
        this.mana = mana;
    }

    @Override
    public void atacar(Personagem alvo) {
        int dano = getAtaque() + (mana / 2);
        System.out.println(getNome() + " lança magia em " + alvo.getNome() + " causando " + dano + " de dano mágico!");
        alvo.setVida(alvo.getVida() - dano);
        mana -= 5; // custo da magia
        if (mana < 0) mana = 0;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public String toString() {
        return super.toString() + " [Mana: " + mana + "]";
    }
}
