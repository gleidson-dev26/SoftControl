package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {
    
    // Altere a senha abaixo caso o seu MySQL local tenha senha diferente (ex: "" ou "root")
    private static final String URL = "jdbc:mysql://localhost:3306/softcontrol?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Jdss@1995"; // <-- CONFIRA SUA SENHA DO MYSQL AQUI!

    public static Connection getConexao() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco MySQL:\n" + e.getMessage(), "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
