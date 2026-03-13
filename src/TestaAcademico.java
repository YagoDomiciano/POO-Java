public class TestaAcademico {

    public static void main(String[] args) {

        Aluno a1 = new Aluno(1, 1001, "Yago", "ADS");
        Aluno a2 = new Aluno(2, 1002, "Pedro", "ADS");

        Disciplina d = new Disciplina(1, "Programação Orientada a Objetos", "Prof. João");

        d.matricularAluno(a1);
        d.matricularAluno(a2);

        d.criarAvaliacao(1, "Prova Semestral");

        Avaliacao av = d.getAvaliacoes().get(0);

        av.adicionarQuestao(1, "Faça um programa com composição", 2.0f);
        av.adicionarQuestao(2, "O que é POO", 3.0f);
        av.adicionarQuestao(3, "Dê um bom dia em java", 5.0f);

        System.out.println(d.toString());
    }
}