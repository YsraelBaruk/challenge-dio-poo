package domain;

public class Curso {
    private String titulo;
    private String descricao;
    private int cargaHoras;

    public Curso(){}

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getCargaHoras() {
        return cargaHoras;
    }

    public void setCargaHoras(int cargaHoras) {
        this.cargaHoras = cargaHoras;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", cargaHoras=" + cargaHoras +
                '}';
    }
}
