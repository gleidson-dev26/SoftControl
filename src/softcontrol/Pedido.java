package softcontrol;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int idPedido;
    private LocalDateTime dataPedido;
    private double valorTotal;
    private Cliente cliente;
    private List<ItemPedido> itens;

    public Pedido(int idPedido, Cliente cliente) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.dataPedido = LocalDateTime.now();
        this.itens = new ArrayList<>();
        this.valorTotal = 0.0;
    }

    public void adicionarItem(ItemPedido item) {
        Produto prod = item.getProduto();
        if (prod.baixarEstoque(item.getQuantidade())) {
            this.itens.add(item);
            calcularTotal();
            System.out.println("Item adicionado: " + prod.getNome() + " (Qtd: " + item.getQuantidade() + ") | Estoque atual: " + prod.getQuantidadeEstoque());
        } else {
            System.out.println("ALERTA (RF06): Estoque insuficiente para '" + prod.getNome() + "'. Disponível: " + prod.getQuantidadeEstoque());
        }
    }

    public double calcularTotal() {
        double soma = 0.0;
        for (ItemPedido item : itens) {
            soma += item.calcularSubtotal();
        }
        this.valorTotal = soma;
        return this.valorTotal;
    }

    public void exibirResumo() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("\n==========================================");
        System.out.println("           RESUMO DO PEDIDO #" + idPedido);
        System.out.println("==========================================");
        System.out.println("Data/Hora: " + dataPedido.format(formato));
        System.out.println("Cliente: " + cliente.getNome() + " (" + cliente.getCpfCnpj() + ")");
        System.out.println("Itens no pedido:");
        for (ItemPedido item : itens) {
            System.out.printf(" - %s | Qtd: %d | Unit: R$ %.2f | Subtotal: R$ %.2f\n",
                    item.getProduto().getNome(), item.getQuantidade(), item.getPrecoUnitario(), item.calcularSubtotal());
        }
        System.out.printf("VALOR TOTAL DO PEDIDO: R$ %.2f\n", valorTotal);
        System.out.println("==========================================\n");
    }

    public int getIdPedido() { return idPedido; }
    public LocalDateTime getDataPedido() { return dataPedido; }
    public double getValorTotal() { return valorTotal; }
    public Cliente getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return itens; }
}
