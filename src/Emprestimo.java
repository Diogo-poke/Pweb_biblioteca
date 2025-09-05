public class Emprestimo
{
    private Livro livro;
    private Leitor leitor;
    private int diasEmprestimos;

    //Get and Set
    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public void setLeitor(Leitor leitor) {
        this.leitor = leitor;
    }

    public int getDiasEmprestimos() {
        return diasEmprestimos;
    }

    public void setDiasEmprestimos(int diasEmprestimos) {
        this.diasEmprestimos = diasEmprestimos;
    }

   //Construtor

    public Emprestimo(Livro livro, Leitor leitor, int diasEmprestimos) {
        this.livro = livro;
        this.leitor = leitor;
        this.diasEmprestimos = diasEmprestimos;
    }
//Metodo

      public double calcularMulta()
    {
       if(diasEmprestimos<=7)
           return 0.00;
     else
        return 2.00*diasEmprestimos;
    }
//Regra de negocio
   public Livro livro ()
   {
      boolean disponivel = true;

      if (disponivel)
             return " O Livro : " + ;

   }



}

