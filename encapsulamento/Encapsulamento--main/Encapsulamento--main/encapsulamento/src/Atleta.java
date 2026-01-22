import java.time.LocalDate;

public class Atleta {

    public String nome;
    public String posicao;
    public int anoNascimento; // Sugestão: mudar nome para clareza
    public String nacionalidade;
    public int altura;
    public int peso;


    public int calcularIdade() {
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - this.anoNascimento;
    }


    public String calcularAposentadoria() {
        int idadeAtual = calcularIdade();
        int idadeAposentadoria = 0;

        String pos = this.posicao.toLowerCase();

        if (pos.equals("defesa") || pos.equals("zagueiro")) {
            idadeAposentadoria = 40;
        } else if (pos.equals("meio-campo")) {
            idadeAposentadoria = 38;
        } else if (pos.equals("atacante")) {
            idadeAposentadoria = 35;
        } else {
            return "Posição não reconhecida para cálculo de aposentadoria.";
        }

        int anosRestantes = idadeAposentadoria - idadeAtual;

        if (anosRestantes <= 0) {
            return "O jogador já atingiu a idade de aposentadoria!";
        } else {
            return "Faltam " + anosRestantes + " anos para a aposentadoria.";
        }
    }

    public String obterTodosDados() {
        return "Atleta: " + nome +
                "\nIdade: " + calcularIdade() +
                "\nPosição: " + posicao +
                "\nStatus: " + calcularAposentadoria();
    }


    public static void main(String[] args) {
        Atleta a = new Atleta();
        a.nome = "Ester";
        a.anoNascimento = 1995;
        a.posicao = "Defesa";

        System.out.println(a.obterTodosDados());
    }
}