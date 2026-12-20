
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoFactory;
import model.Produto;

public class ProdutoDAO {

    // Cadastrar um produto
    public void inserir(Produto produto) throws SQLException {

    	String sql = "INSERT INTO produto (nome, preco, tempo_jogado, imagem, genero, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setDouble(3, produto.getTempoJogado());
            stmt.setString(4, produto.getImagem());
            stmt.setString(5, produto.getGenero());
            stmt.setString(6, produto.getStatus());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    produto.setId(rs.getInt(1));
                }
            }
        }
    }

    // Listar todos os produtos
    public List<Produto> listar() throws SQLException {

        List<Produto> produtos = new ArrayList<>();

        String sql = "SELECT * FROM produto ORDER BY id";

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Produto produto = new Produto();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setTempoJogado(rs.getDouble("tempo_jogado"));
                produto.setImagem(rs.getString("imagem"));
                produto.setGenero(rs.getString("genero"));
                produto.setStatus(rs.getString("status"));

                produtos.add(produto);
            }
        }

        return produtos;
    }

    // Buscar produto pelo ID
    public Produto buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM produto WHERE id = ?";

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Produto produto = new Produto();

                    produto.setId(rs.getInt("id"));
                    produto.setNome(rs.getString("nome"));
                    produto.setPreco(rs.getDouble("preco"));
                    produto.setTempoJogado(rs.getDouble("tempo_jogado"));
                    produto.setImagem(rs.getString("imagem"));
                    produto.setGenero(rs.getString("genero"));
                    produto.setStatus(rs.getString("status"));

                    return produto;
                }
            }
        }

        return null;
    }

    // Atualizar produto
    public void atualizar(Produto produto) throws SQLException {

    	String sql = "UPDATE produto SET nome = ?, preco = ?, tempo_jogado = ?, imagem = ?, genero = ?, status = ? WHERE id = ?";

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

        	stmt.setString(1, produto.getNome());
        	stmt.setDouble(2, produto.getPreco());
        	stmt.setDouble(3, produto.getTempoJogado());
        	stmt.setString(4, produto.getImagem());
        	stmt.setString(5, produto.getGenero());
        	stmt.setString(6, produto.getStatus());
        	stmt.setInt(7, produto.getId());

            stmt.executeUpdate();
        }
    }

    // Excluir produto
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }
}
