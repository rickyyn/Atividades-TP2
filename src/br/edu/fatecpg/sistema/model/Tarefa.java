package br.edu.fatecpg.sistema.model;

public class Tarefa {
    private int id;
    private boolean status;
    private String nome;
    private String categoria;

    public Tarefa( int id, boolean status,String nome, String categoria) {
        this.nome = nome;
        this.id = id;
        this.status = status;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public boolean isStatus() {
        return status;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "id='" + id + '\'' +
                ", nome=" + nome +
                ", status=" + (status ? " Concluida" : " Pendente") +
                ", categoria='" + categoria + '\'' +
                '}'+ "\n";
    }
}
