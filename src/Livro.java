import br.com.etechas.biblioteca.enums.GeneroLivro;

public class Livro
{
   private String titulo;
   private String autor;
   private int anoPublicacao;
   private GeneroLivro genero;
   private boolean disponivel;

   //Get and setter
   public String getTitulo() {
      return titulo;
   }

   public void setTitulo(String titulo) {
      this.titulo = titulo;
   }

   public String getAutor() {
      return autor;
   }

   public void setAutor(String autor) {
      this.autor = autor;
   }

   public int getAnoPublicacao() {
      return anoPublicacao;
   }

   public void setAnoPublicacao(int anoPublicacao) {
      this.anoPublicacao = anoPublicacao;
   }

   public GeneroLivro getGenero() {
      return genero;
   }

   public void setGenero(GeneroLivro genero) {
      this.genero = genero;
   }

   public boolean isDisponivel() {
      return disponivel;
   }

// To String
   public String toString() {
      return "Livro{" +
              "titulo='" + titulo + '\'' +
              ", autor='" + autor + '\'' +
              ", anoPublicacao=" + anoPublicacao +
              ", genero=" + genero +
              ", disponivel=" + disponivel +
              '}';
   }
   //Construtor

   public Livro(String titulo, String autor, int anoPublicacao, GeneroLivro genero, boolean disponivel) {
      this.titulo = titulo;
      this.autor = autor;
      this.anoPublicacao = anoPublicacao;
      this.genero = genero;
      this.disponivel = disponivel;
   }

   public void setDisponivel(boolean disponivel) {
      this.disponivel = disponivel;

   }
}
