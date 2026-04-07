package br.com.seuprojeto.model;

// classe abstrata como o prof pediu, não da mais pra dar new Usuario() direto
public abstract class Usuario {
    private String nome;
    private String telefone;

    public Usuario(String nome, String telefone) {
        setNome(nome);
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // metodo comum q as classes filhas vão herdar
    public void exibirDados() {
        System.out.println("Nome: " + nome + " | Tel: " + telefone);
    }
}