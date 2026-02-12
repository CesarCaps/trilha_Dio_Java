package contabanco;
import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Olá, seja bem-vindo ao Banco");
        System.out.println("Digite o número da conta:");
        int numeroConta = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Digite o nome do agência:");
        String nomeAgencia = scanner.nextLine();
        System.out.println("Digite o nome do titular da conta:");
        String nomeTitular = scanner.nextLine();
        System.out.println("Digite o saldo da conta:");
        double saldo = scanner.nextDouble();
        System.out.println("Olá " + nomeTitular + ", obrigado por criar uma conta em nosso banco, sua agência é " + nomeAgencia + ", conta " + numeroConta + " e seu saldo R$" + saldo + " já está disponível para saque.");
    }
}
