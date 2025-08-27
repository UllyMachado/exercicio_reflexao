package org.example;

public class Pai extends Pessoa{
    private String cor;

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public String getTipoVoz() {
        return "Voz grossa";
    }
}
