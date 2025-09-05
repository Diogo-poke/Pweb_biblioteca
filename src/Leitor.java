public class Leitor
{
    private String nome;
    private String cpf;
    private String telefone;
    private int livrosEmprestados;

    //Get and Set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getLivrosEmprestados() {
        return livrosEmprestados;
    }
    //Construtor

    public Leitor(String nome, String cpf, String telefone, int livrosEmprestados) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.livrosEmprestados = livrosEmprestados;
    }

    public void setLivrosEmprestados(int livrosEmprestados) {
        this.livrosEmprestados = livrosEmprestados;


    }
    //Regra de Negocio
    public String Leitor ()
        {
           int  livrosEmprestados = 3;

            if(Leitor(this.nome) <= livrosEmprestados)
                return "Pode emprestar ao mesmo tempo";
            else
                return "Nao pode emprestr ao mesmo tempo";
        }

}
