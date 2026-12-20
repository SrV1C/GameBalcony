
package model;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private double tempoJogado;
    private String imagem;
    private String genero;
    private String status;

    public Produto() {

    }

    public Produto(int id, String nome, double preco, double tempoJogado) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.tempoJogado = tempoJogado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getTempoJogado() {
        return tempoJogado;
    }

    public void setTempoJogado(double tempoJogado) {
        this.tempoJogado = tempoJogado;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
