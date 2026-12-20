
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoFactory;
import model.Achievement;

public class AchievementDAO {

    public void inserir(Achievement achievement) throws SQLException {

        String sql = "INSERT INTO achievement "
                + "(produto_id, nome, descricao, desbloqueada, data_desbloqueio) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, achievement.getProdutoId());
            stmt.setString(2, achievement.getNome());
            stmt.setString(3, achievement.getDescricao());
            stmt.setBoolean(4, achievement.isDesbloqueada());
            stmt.setDate(5, achievement.getDataDesbloqueio());

            stmt.executeUpdate();
        }
    }

    public List<Achievement> listarPorProduto(int produtoId)
            throws SQLException {

        List<Achievement> achievements = new ArrayList<>();

        String sql = "SELECT * FROM achievement WHERE produto_id = ? "
                + "ORDER BY id";

        try (Connection conn = ConexaoFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, produtoId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Achievement achievement = new Achievement();

                    achievement.setId(rs.getInt("id"));
                    achievement.setProdutoId(rs.getInt("produto_id"));
                    achievement.setNome(rs.getString("nome"));
                    achievement.setDescricao(rs.getString("descricao"));
                    achievement.setDesbloqueada(
                            rs.getBoolean("desbloqueada"));
                    achievement.setDataDesbloqueio(
                            rs.getDate("data_desbloqueio"));

                    achievements.add(achievement);
                }
            }
        }

        return achievements;
    }

    public Achievement buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM achievement WHERE id = ?";

        try (Connection conn = ConexaoFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Achievement achievement = new Achievement();

                    achievement.setId(rs.getInt("id"));
                    achievement.setProdutoId(rs.getInt("produto_id"));
                    achievement.setNome(rs.getString("nome"));
                    achievement.setDescricao(rs.getString("descricao"));
                    achievement.setDesbloqueada(
                            rs.getBoolean("desbloqueada"));
                    achievement.setDataDesbloqueio(
                            rs.getDate("data_desbloqueio"));

                    return achievement;
                }
            }
        }

        return null;
    }

    public void atualizar(Achievement achievement) throws SQLException {

        String sql = "UPDATE achievement SET nome = ?, descricao = ?, "
                + "desbloqueada = ?, data_desbloqueio = ? "
                + "WHERE id = ?";

        try (Connection conn = ConexaoFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, achievement.getNome());
            stmt.setString(2, achievement.getDescricao());
            stmt.setBoolean(3, achievement.isDesbloqueada());
            stmt.setDate(4, achievement.getDataDesbloqueio());
            stmt.setInt(5, achievement.getId());

            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM achievement WHERE id = ?";

        try (Connection conn = ConexaoFactory.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
