package br.com.seuprojeto.model;

public class Restaurante {
    // atributos protegidos com private
    private String nome;
    private String endereco;
    private String categoria;

    // construtor garantindo que o objeto não nasça zoado
    public Restaurante(String nome, String endereco, String categoria) {
        setNome(nome);
        this.endereco = endereco;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    // regra de negocio: restaurante tem que ter nome
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O nome do restaurante não pode ser vazio.");
        }
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // metodo pra printar os dados na tela
    public void exibirDados() {
        System.out.println("--- Dados do Restaurante ---");
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: " + endereco);
        System.out.println("Categoria: " + categoria);
        System.out.println("----------------------------\n");
    }
}