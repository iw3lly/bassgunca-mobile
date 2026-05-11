package com.example.bassguncav1.model;

public class Usuario {
    private int id;
    private String nome;
    private String vulgo;
    private String bio;
    private String funcoes;
    private String redesSociais;

    // Construtor vazio (necessário para algumas bibliotecas)
    public Usuario() {}

    // Construtor completo
    public Usuario(int id, String nome, String vulgo, String bio, String funcoes, String redesSociais) {
        this.id = id;
        this.nome = nome;
        this.vulgo = vulgo;
        this.bio = bio;
        this.funcoes = funcoes;
        this.redesSociais = redesSociais;
    }

    // Getters e Setters (permitem ler e alterar os dados)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVulgo() { return vulgo; }
    public void setVulgo(String vulgo) { this.vulgo = vulgo; }

    public String getFuncoes() { return funcoes; }
    public void setFuncoes(String funcoes) { this.funcoes = funcoes; }

    // Dica: Este método ajuda a verificar se o utilizador pode criar eventos
    public boolean ehProdutor() {
        if (funcoes == null) return false;
        String f = funcoes.toUpperCase();
        return f.contains("PRODUTOR") || f.contains("EVENTO");
    }
}