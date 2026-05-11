package com.example.bassguncav1.model;

public class Evento {
    private int id;
    private String titulo;
    private String dataHora;
    private String local;
    private int idProdutor;

    public Evento() {}

    public Evento(int id, String titulo, String dataHora, String local, int idProdutor) {
        this.id = id;
        this.titulo = titulo;
        this.dataHora = dataHora;
        this.local = local;
        this.idProdutor = idProdutor;
    }

    // --- Getters e Setters Completos ---

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDataHora() { return dataHora; }
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public int getIdProdutor() { return idProdutor; }
    public void setIdProdutor(int idProdutor) { this.idProdutor = idProdutor; }
}