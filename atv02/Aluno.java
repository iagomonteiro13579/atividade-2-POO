package atv02;

public class Aluno {
    private String matricula;
    private String nome;
    private String email;
    private String serie;
    private String ira;
    protected double valorBase = 1000;

    public Aluno(String matricula, String nome, String email, String serie, String ira) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.serie = serie;
        this.ira = ira;
    }

    public double calcularMensalidade() {
        return valorBase;
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSerie() { return serie; }
    public String getIra() { return ira; }
}