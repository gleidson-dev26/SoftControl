package dao;

import conexao.Conexao;
import java.sql.*;
import softcontrol.ItemPedido;
import softcontrol.Pedido;

public class PedidoDAO {

    public int salvarPedidoCompleto(Pedido pedido) {
        String sqlPedido = "INSERT INTO pedidos (valor_total, id_cliente) VALUES (?, ?)";
        String sqlItem = "INSERT INTO itens_pedido (id_pedido, id_produto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmtPed = conn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
            
            stmtPed.setDouble(1, pedido.getValorTotal());
            stmtPed.setInt(2, pedido.getCliente().getIdCliente());
            stmtPed.executeUpdate();

            ResultSet rs = stmtPed.getGeneratedKeys();
            if (rs.next()) {
                int idPedidoGerado = rs.getInt(1);
                ProdutoDAO prodDAO = new ProdutoDAO();

                for (ItemPedido item : pedido.getItens()) {
                    try (PreparedStatement stmtItem = conn.prepareStatement(sqlItem)) {
                        stmtItem.setInt(1, idPedidoGerado);
                        stmtItem.setInt(2, item.getProduto().getIdProduto());
                        stmtItem.setInt(3, item.getQuantidade());
                        stmtItem.setDouble(4, item.getPrecoUnitario());
                        stmtItem.executeUpdate();
                    }
                    // Atualiza o estoque definitivo no MySQL
                    prodDAO.atualizarEstoque(item.getProduto().getIdProduto(), item.getProduto().getQuantidadeEstoque());
                }
                return idPedidoGerado;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar pedido: " + e.getMessage());
        }
        return -1;
    }

    public int contarPedidos() {
        String sql = "SELECT COUNT(*) AS total FROM pedidos";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao contar pedidos: " + e.getMessage());
        }
        return 0;
    }
}
