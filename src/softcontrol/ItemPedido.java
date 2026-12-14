package softcontrol;

public class ItemPedido {
    private int idItem;
    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido(int idItem, Produto produto, int quantidade) {
        this.idItem = idItem;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco();
    }

    public double calcularSubtotal() {
        return this.quantidade * this.precoUnitario;
    }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
}
