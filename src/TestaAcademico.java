public class TestaAcademico {

    public static void main(String[] args){

        Aluno al1 = new Aluno(1,"Joao","2021001","Computacao");
        Aluno al2 = new Aluno(2,"Maria","2021002","Computacao");

        Disciplina disc1 = new Disciplina(10,"Programacao Orientada a Objetos","Prof Carlos");

        disc1.matricularAluno(al1);
        disc1.matricularAluno(al2);

        disc1.criarAvaliacao(1,"Prova Semestral");

        Avaliacao av = disc1.getListaAvaliacoes().get(0);

        av.adicionarQuestao(1,"Explique o que é POO",2);
        av.adicionarQuestao(2,"Explique heranca",3);
        av.adicionarQuestao(3,"Explique polimorfismo",5);

        System.out.println(disc1.toString());
    }
}