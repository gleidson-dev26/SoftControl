package softcontrol;

import java.util.Scanner;

public class SoftControl {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Simulando Administrador padrão (RF01)
        Usuario admin = new Usuario(1, "Gleidson Luciano", "admin", "1234");

        System.out.println("==========================================");
        System.out.println("       SISTEMA SOFTCONTROL v1.0");
        System.out.println("==========================================");
        System.out.print("Login: ");
        String loginDigitado = scanner.nextLine();
        System.out.print("Senha: ");
        String senhaDigitada = scanner.nextLine();

        if (!admin.autenticar(loginDigitado, senhaDigitada)) {
            System.out.println("\n[ERRO] Acesso negado! Login ou senha inválidos.");
            scanner.close();
            return;
        }

        System.out.println("\n[OK] Bem-vindo, " + admin.getNome() + "!\n");

        // 2. Simulando Fornecedor e Produto cadastrados (RF02 e RF03)
        Fornecedor fornecedor1 = new Fornecedor(1, "Tech Bahia Distribuidora", "12.345.678/0001-99", "(71) 99999-0000", "contato@techbahia.com", "Av. Principal, 100");
        Produto produto1 = new Produto(101, "Monitor LED 24 Pol", "MON-24", "Informática", 750.00, 10, fornecedor1);

        // 3. Protótipo de Cadastro de Cliente via teclado (RF04)
        System.out.println("--- CADASTRO DE NOVO CLIENTE (RF04) ---");
        System.out.print("Nome do Cliente: ");
        String nomeCliente = scanner.nextLine();
        System.out.print("CPF ou CNPJ: ");
        String docCliente = scanner.nextLine();
        System.out.print("Telefone: ");
        String telCliente = scanner.nextLine();

        Cliente cliente1 = new Cliente(1, nomeCliente, docCliente, telCliente, "cliente@email.com", "Rua das Flores, 50");
        cliente1.cadastrar();
        System.out.println();

        // 4. Protótipo de Novo Pedido e Baixa de Estoque (RF05 e RF06)
        System.out.println("--- NOVO PEDIDO (RF05 / RF06) ---");
        System.out.println("Produto disponível: " + produto1.getNome() + " (Cód: " + produto1.getCodigo() + ")");
        System.out.printf("Preço Unitário: R$ %.2f | Estoque Atual: %d unidades\n", produto1.getPreco(), produto1.getQuantidadeEstoque());
        System.out.print("Digite a quantidade que deseja vender ao cliente: ");
        int qtdVenda = scanner.nextInt();

        Pedido pedido1 = new Pedido(1001, cliente1);
        ItemPedido item1 = new ItemPedido(1, produto1, qtdVenda);
        
        pedido1.adicionarItem(item1);
        pedido1.exibirResumo();

        scanner.close();
    }
}
