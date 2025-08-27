package org.example;

public class Filho extends Pessoa{
    private String cabelo;

    public String getCabelo() {
        return cabelo;
    }

    public void setCabelo(String cabelo) {
        this.cabelo = cabelo;
    }

    @Override
    public String getTipoVoz() {
        return "Voz fina";
    }
}
