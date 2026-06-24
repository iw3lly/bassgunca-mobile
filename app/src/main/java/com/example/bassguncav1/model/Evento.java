package com.example.bassguncav1.model;

public class Evento {

    private int id;
    private String nome;
    private String data;
    private String local;
    private String imagem;
    private String listaArtistas;
    private int interessados;

    public Evento() {
    }

    public Evento(int id, String nome, String data, String local, String imagem) {
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.imagem = imagem;
        this.listaArtistas = "";
        this.interessados = 0;
    }

    public Evento(int id, String nome, String data, String local, String imagem, String listaArtistas, int interessados) {
        this.id = id;
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.imagem = imagem;
        this.listaArtistas = listaArtistas;
        this.interessados = interessados;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    public String getListaArtistas() { return listaArtistas; }
    public void setListaArtistas(String listaArtistas) { this.listaArtistas = listaArtistas; }

    public int getInteressados() { return interessados; }
    public void setInteressados(int interessados) { this.interessados = interessados; }
}
