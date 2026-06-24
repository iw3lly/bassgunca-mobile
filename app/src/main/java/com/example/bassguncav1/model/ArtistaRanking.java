package com.example.bassguncav1.model;

public class ArtistaRanking {
    private String nome;
    private int totalEventos;
    private int hypeTotal;

    public ArtistaRanking(String nome) {
        this.nome = nome;
        this.totalEventos = 0;
        this.hypeTotal = 0;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getTotalEventos() { return totalEventos; }
    public void setTotalEventos(int totalEventos) { this.totalEventos = totalEventos; }
    public int getHypeTotal() { return hypeTotal; }
    public void setHypeTotal(int hypeTotal) { this.hypeTotal = hypeTotal; }
}