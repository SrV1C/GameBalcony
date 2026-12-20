
package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    private static final String URL =
        System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://localhost:3306/gamestore?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
        );

    private static final String USUARIO =
        System.getenv().getOrDefault("DB_USER", "gamestore_app");

    private static final String SENHA =
        System.getenv("DB_PASSWORD");

    private static Connection conexao;

    private ConexaoFactory() {
    }

    public static Connection getConexao() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Driver JDBC do MySQL não encontrado.", e
            );
        }

        if (SENHA == null || SENHA.isEmpty()) {
            throw new SQLException(
                "A variável DB_PASSWORD não foi configurada."
            );
        }

        if (conexao == null || conexao.isClosed()) {
            conexao = DriverManager.getConnection(
                URL, USUARIO, SENHA
            );
        }

        return conexao;
    }
}
