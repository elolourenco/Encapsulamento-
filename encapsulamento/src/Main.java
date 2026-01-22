public class Main {
    public static void main(String[] args) {
        // 1. Criamos uma instância (objeto) da classe Atleta
        Atleta jogador = new Atleta();

        // 2. Preenchemos os dados do jogador
        jogador.nome = "Ester Oliveira";
        jogador.anoNascimento = 1995;
        jogador.posicao = "Zagueiro"; // Pode ser "Defesa", "Meio-campo" ou "Atacante"
        jogador.nacionalidade = "Brasil";
        jogador.altura = 170;
        jogador.peso = 65;

        // 3. Chamamos o método que exibe as informações e o cálculo de aposentadoria
        System.out.println("--- Dados do Atleta ---");
        System.out.println(jogador.obterTodosDados());

        // Exemplo extra: acessando apenas a idade se desejar
        // int idade = jogador.calcularIdade();
        // System.out.println("Idade calculada isoladamente: " + idade);
    }

}