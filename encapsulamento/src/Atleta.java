import java.time.LocalDate;

public class Atleta {

    public String nome;
    public String  posicao;
    public int dataDeNascimento;
    public String nacionalidade;
    public int altura;
    public int peso;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public int getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(int dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }
    public String obterTodosDados() {
        int idade = 1990 - this.dataDeNascimento;
        double faixaEtaria = calcularIdade();

        public static void main(String[] args) {
            Atleta a = new Atleta();
            a.setNome("Ester");
            a.setNacionalidade("Brasil");
            a.setDataDeNascimento(1990);
            a.setPosicao("Zagueiro");
            a.setAltura(170);
            a.setPeso(100);


            System.out.println(a.obterTodosDados());
        }
    }


    public int calcularIdade() {
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - this.dataDeNascimento;
    }


}
