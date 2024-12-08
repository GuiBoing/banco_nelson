import java.util.Scanner;

public class Banco {
    public static double userSaldo = 100.00;
    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        intro();
        saldo();
        options();
    }

    public static void intro() {
        System.out.println("""
                    bem vindo! USER
                """);
    }

    public static void saldo() {
        System.out.println("seu saldo é:" + userSaldo);
    }

    public static void options() {
        System.out.println("""
                selecione uma das opções:
                0 - Sair
                1 - Saldo
                2 - Trasnferir
                3 - Receber
                """);
        int opcao = scan.nextInt();

        switch (opcao) {
            case 0:
                break;
            case 1:
                saldo();
                options();
                break;
            case 2:
                transferir();
                options();
                break;
            case 3:
                receber();
                options();
                break;

            default:
                System.out.println("Erro defina novamente a função desejada:");
                options();
        }
    }

    public static void transferir() {
        saldo();
        System.out.println("indique valor da transferencia/pagamento:");
        int value = scan.nextInt();
        if(value > userSaldo){
            System.out.println("valor superior a saldo da conta");
            transferir();
        }else{
            userSaldo = userSaldo - value;
            saldo();
        }
    }

    public static void receber() {
        System.out.println("saldo atual:" + userSaldo);
        System.out.println("indique valor à ser recebido:");
        int value = scan.nextInt();
        userSaldo = userSaldo + value;
        System.out.println("saldo atual:" + userSaldo);
        }
}
