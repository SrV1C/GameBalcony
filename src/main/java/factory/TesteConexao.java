
package factory;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        try {
            Connection conexao = ConexaoFactory.getConexao();

            if (conexao != null && !conexao.isClosed()) {
                System.out.println("Conexao com o MySQL estabelecida!");
                System.out.println("Banco: gamestore");
            }

            conexao.close();

        } catch (Exception e) {
            System.out.println("Erro ao conectar com o MySQL:");
            e.printStackTrace();
        }
    }
}
