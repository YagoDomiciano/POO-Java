public class Aluno {
    public int id, ra;
    public String nome, curso;

    public Aluno() {
    }

    public Aluno(int id, int ra, String nome, String curso){
        setId(id);
        setRa(ra);
        setNome(nome);
        setCurso(curso);
    }

    public int getId(){
        return id;
    }

    public int getRa(){
        return ra;
    }

    public String getNome(){
        return nome;
    }

    public String getCurso(){
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", ra=" + ra +
                ", nome='" + nome + '\'' +
                ", curso='" + curso + '\'' +
                '}';
    }
}