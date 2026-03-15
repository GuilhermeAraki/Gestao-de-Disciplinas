import java.util.ArrayList;

public class Avaliacao {

    private int id;
    private String nome;
    private ArrayList<Questao> listaQuestoes;

    public Avaliacao(){
        this.listaQuestoes = new ArrayList<>();
    }

    public Avaliacao(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.listaQuestoes = new ArrayList<>();
    }

    public void adicionarQuestao(int numero, String texto, float valor){
        Questao aux = new Questao(numero, texto, valor);
        this.listaQuestoes.add(aux);
        System.out.println("Questao adicionada com sucesso");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Questao> getListaQuestoes() {
        return listaQuestoes;
    }

    public void setListaQuestoes(ArrayList<Questao> listaQuestoes) {
        this.listaQuestoes = listaQuestoes;
    }

    @Override
    public String toString() {
        return "\nAvaliacao{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", questoes=" + listaQuestoes +
                '}';
    }
}