package hospital;

public class Paciente {
    private String nome;
    private int idade;
    private String setor;

    public Paciente(String nome, int idade, String setor) {
        this.nome = nome;
        this.idade = idade;
        this.setor = setor;
    }

    public String getNome() {
        return nome;
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos) - Setor: " + setor;
    }
}