package Projeto.RPG;

import Projeto.RPG.modelo.Personagem.Arqueiro;
import Projeto.RPG.modelo.Personagem.Guerreiro;
import Projeto.RPG.modelo.Personagem.Mago;
import Projeto.RPG.modelo.Personagem.Personagem;

public class Main {
    public static void main(String[] args) {
        // Criando personagens usando polimorfismo
        Personagem guerreiro = new Guerreiro("Rafael", 120, 15, 10);
        Personagem mago = new Mago("Merlin", 80, 12, 30);
        Personagem arqueiro = new Arqueiro("Legolas", 90, 10, 20);

        System.out.println("=== Status Inicial ===");
        System.out.println(guerreiro);
        System.out.println(mago);
        System.out.println(arqueiro);

        int totalRodadas = 5; // numero de rodadas

        for (int rodada = 1; rodada <= totalRodadas; rodada++) {
            System.out.println("\n=== Rodada " + rodada + " ===");

            // Verifica se algum personagem está vivo antes de atacar
            if (guerreiro.getVida() > 0 && mago.getVida() > 0) {
                guerreiro.atacar(mago);
            }
            if (mago.getVida() > 0 && arqueiro.getVida() > 0) {
                mago.atacar(arqueiro);
            }
            if (arqueiro.getVida() > 0 && guerreiro.getVida() > 0) {
                arqueiro.atacar(guerreiro);
            }

            System.out.println("\n=== Status Atual ===");
            System.out.println(guerreiro);
            System.out.println(mago);
            System.out.println(arqueiro);
        }

        System.out.println("\n=== Batalha Finalizada ===");
    }
}