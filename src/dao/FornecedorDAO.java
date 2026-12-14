package dao;

import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import softcontrol.Fornecedor;

public class FornecedorDAO {

    public boolean salvar(Fornecedor f) {
        String sql = "INSERT INTO fornecedores (razao_social, cnpj, telefone, email, endereco) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, f.getRazaoSocial());
            stmt.setString(2, f.getCnpj());
            stmt.setString(3, f.getTelefone());
            stmt.setString(4, f.getEmail());
            stmt.setString(5, f.getEndereco());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar fornecedor: " + e.getMessage());
            return false;
        }
    }

    public List<Fornecedor> listar(String filtro) {
        List<Fornecedor> lista = new ArrayList<>();
        String sql = "SELECT * FROM fornecedores WHERE razao_social LIKE ? OR cnpj LIKE ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + filtro + "%");
            stmt.setString(2, "%" + filtro + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Fornecedor(
                    rs.getInt("id_fornecedor"),
                    rs.getString("razao_social"),
                    rs.getString("cnpj"),
                    rs.getString("telefone"),
                    rs.getString("email"),
                    rs.getString("endereco")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar fornecedores: " + e.getMessage());
        }
        return lista;
    }
}
