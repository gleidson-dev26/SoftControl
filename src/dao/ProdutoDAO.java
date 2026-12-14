package dao;

import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import softcontrol.Fornecedor;
import softcontrol.Produto;

public class ProdutoDAO {

    public boolean salvar(Produto p) {
        String sql = "INSERT INTO produtos (nome, codigo, categoria, preco, quantidade_estoque, id_fornecedor) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCodigo());
            stmt.setString(3, p.getCategoria());
            stmt.setDouble(4, p.getPreco());
            stmt.setInt(5, p.getQuantidadeEstoque());
            stmt.setInt(6, p.getFornecedor() != null ? p.getFornecedor().getIdFornecedor() : 1);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar produto: " + e.getMessage());
            return false;
        }
    }

    public List<Produto> listar(String filtro) {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE nome LIKE ? OR codigo LIKE ? OR categoria LIKE ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + filtro + "%");
            stmt.setString(2, "%" + filtro + "%");
            stmt.setString(3, "%" + filtro + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor(rs.getInt("id_fornecedor"), "", "", "", "", "");
                lista.add(new Produto(
                    rs.getInt("id_produto"),
                    rs.getString("nome"),
                    rs.getString("codigo"),
                    rs.getString("categoria"),
                    rs.getDouble("preco"),
                    rs.getInt("quantidade_estoque"),
                    f
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }
        return lista;
    }

    public void atualizarEstoque(int idProduto, int novoEstoque) {
        String sql = "UPDATE produtos SET quantidade_estoque = ? WHERE id_produto = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, novoEstoque);
            stmt.setInt(2, idProduto);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar estoque: " + e.getMessage());
        }
    }
}
