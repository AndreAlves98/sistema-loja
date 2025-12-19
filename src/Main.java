import entidades.Compra;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("====SISTEMA LOJA FASHION====");
        System.out.print("Nome do Cliente: ");
        String nome = input.nextLine();

        System.out.print("CPF do Cliente (11 Dígitos):");
        String cpf = input.nextLine();

        System.out.print("Valor da Peça R$: ");
        double valor = input.nextDouble();
        input.nextLine();


        //Criando o objeto da compra (Instanciação)
        Compra minhaCompra = new Compra(nome, cpf, valor);

        System.out.println("\n--- OPÇÕES DE PAGAMENTO ---");
        System.out.println("[1] Débito (Valor Final com Desconto)");
        System.out.println("[2] Crédito (3x com Juros)");
        System.out.print("Escolha a opção: ");
        int opcao = input.nextInt();

        System.out.println("\n=== RESUMO DA VENDA ===");
        System.out.println("Cliente: " + minhaCompra.getNomeCliente());
        System.out.println("CPF: " + minhaCompra.getCpf());

        if (opcao == 1) {
            System.out.println("Tipo: Pagamento no Débito");
            System.out.println("Valor a Pagar R$: " + minhaCompra.calcularValorFinal());
        } else {
            System.out.println("Tipo: Crédito Parcelado (3x)");
            System.out.println("Valor das Parcelas R$: " + (minhaCompra.calcularTotalComJuros() / 3));
            System.out.println("Total com Juros R$: " + minhaCompra.calcularTotalComJuros());
        }

        System.out.println("========================");
        input.close();
    }
}

