import java.sql.Time;
import java.time.LocalDate;
public class Musicas {
    public int id;
    public String titulo;
    public String Artista;
    private double duracao;
    public LocalDate lancamento;
    public Genero genero;
    public String album;
    public int reproducao;

    //met get
    public double getDuracao() {
        return duracao;

    }

    // metodo set || musica.setDuracao(3)
    public void setDuracao(double duracao) {
        if (duracao > 0) {
            this.duracao = duracao;
        } else {
            IO.println("Duração não pode ser negativa");
        }
    }
}