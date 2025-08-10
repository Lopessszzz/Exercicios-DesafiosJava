public class App {
    public static void main(String[] args) throws Exception {
        var saldo = 25;
        System.out.println("Digite o valor do saque: ");
        var valorSolicitado = System.in.read();
        if (valorSolicitado < 0) {
            System.out.println("Valor inválido. O valor do saque não pode ser negativo.");
        } else if (valorSolicitado > saldo) {
            System.out.println("Saldo insuficiente para realizar o saque.");
        } else {
            saldo -= valorSolicitado;
            System.out.println("Saque realizado com sucesso! Saldo restante: " + saldo);
        }
    }
}
