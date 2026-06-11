public class Aluno {
    string nome;
    int idade;
    double nota1;
    double nota2;
    double nota3;

    //Construct

    this.nome = nome;
    this.idade = idade;
    this.nota1 = nota1;
    this.nota2 = nota2;
    this.nota3 = nota3;

    public

    void estudar (){
        System.out.println(nome + "Esta estudando.");
    }

    void exibirDados (){
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Nota: " + nota);
    }

    public string getNome() {
        return nome;
    }

    public void setNome(string nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    
}