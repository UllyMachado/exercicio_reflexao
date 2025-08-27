package org.example;

public class Main {
    public static void main(String[] args) {
        Avo avo = new Avo();
        avo.setNome("Ermelino");
        avo.setIdade(87);

        Pai pai = new Pai();
        pai.setNome("Leandro");
        pai.setCor("Branco");

        Filho filho = new Filho();
        filho.setNome("Pedro");
        filho.setCabelo("Castanho");

        Reflexao reflexao = new Reflexao();
        reflexao.reflexao(avo);
        System.out.println("\n\n");
        reflexao.reflexao(pai);
        System.out.println("\n\n");
        reflexao.reflexao(filho);
        System.out.println("\n\n");

    }
}