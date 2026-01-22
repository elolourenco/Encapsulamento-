public class Cliente {

    private String nome;
    private int nascimento;
    private int altura;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNascimento() {
        return nascimento;
    }

    public void setNascimento(int nascimento) {
        this.nascimento = nascimento;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void exibirDados() {
        System.out.println("--- Dados do Cliente ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Ano de Nascimento: " + this.nascimento);
        System.out.println("Altura: " + this.altura + " cm");
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        Cliente c1 = new Cliente();
        c1.setNome("Ester Lourenço");
        c1.setNascimento(1990);
        c1.setAltura(170);
    }
}
