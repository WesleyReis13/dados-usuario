import java.util.Scanner;

public class DadosUsuarios {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem vindo!");

        System.out.println("Agora, digite seu nome completo:");
        String nome = scanner.nextLine();

        System.out.println("Agora, digite seu CPF:");
        String cpf = scanner.nextLine();

        System.out.println("Agora, digite sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Agora, digite seu peso:");
        float peso = scanner.nextFloat();

        System.out.println("Agora, digite sua altura:");
        float altura = scanner.nextFloat();

        scanner.nextLine();

        System.out.println("Seu estado civil:");
        String estadoCivil = scanner.nextLine();

        scanner.close();

        System.out.println("O seu nome completo é " + nome + ", seu CPF é " + cpf + ", sua idade " + idade + ", seu peso "+ peso + ", sua altura " + altura + ", seu estado civil " + estadoCivil);
    }
}
