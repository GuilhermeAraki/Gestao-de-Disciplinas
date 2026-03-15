import java.util.ArrayList;

public class Disciplina {

    private int id;
    private String nome;
    private String professor;

    private ArrayList<Aluno> listaAlunos;
    private ArrayList<Avaliacao> listaAvaliacoes;

    public Disciplina(){
        this.listaAlunos = new ArrayList<>();
        this.listaAvaliacoes = new ArrayList<>();
    }

    public Disciplina(int id, String nome, String professor){
        this.id = id;
        this.nome = nome;
        this.professor = professor;
        this.listaAlunos = new ArrayList<>();
        this.listaAvaliacoes = new ArrayList<>();
    }

    public void matricularAluno(Aluno a){
        this.listaAlunos.add(a);
        System.out.println("Aluno matriculado com sucesso");
    }

    public void criarAvaliacao(int id, String nome){
        Avaliacao aux = new Avaliacao(id, nome);
        this.listaAvaliacoes.add(aux);
        System.out.println("Avaliacao criada com sucesso");
    }

    public ArrayList<Avaliacao> getListaAvaliacoes() {
        return listaAvaliacoes;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", professor='" + professor + '\'' +
                ", alunos=" + listaAlunos +
                ", avaliacoes=" + listaAvaliacoes +
                '}';
    }
}