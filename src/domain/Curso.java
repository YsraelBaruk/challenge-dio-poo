package domain;

public class Curso extends Conteudo{
    private int cargaHoras;

    public Curso(){}

    @Override
    public double calcularXP() {
        return XP_PADRAO * cargaHoras;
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
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", cargaHoras=" + cargaHoras +
                '}';
    }
}
