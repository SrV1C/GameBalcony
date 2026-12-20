
package command;

import java.sql.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AchievementDAO;
import model.Achievement;

import dao.ProdutoDAO;
import model.Produto;

public class SalvarAchievementCommand implements Command {

    @Override
    public String executar(HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String idTexto = request.getParameter("id");
        String produtoIdTexto = request.getParameter("produtoId");
        String nome = request.getParameter("nome");
        String descricao = request.getParameter("descricao");
        String desbloqueadaTexto = request.getParameter("desbloqueada");
        String dataTexto = request.getParameter("dataDesbloqueio");

        if (produtoIdTexto == null || produtoIdTexto.trim().isEmpty()) {

            request.setAttribute("erro", "Jogo não informado.");

            return "/WEB-INF/views/formAchievement.jsp";
        }

        if (nome == null || nome.trim().isEmpty()) {

            int produtoId = Integer.parseInt(produtoIdTexto);

            ProdutoDAO produtoDAO = new ProdutoDAO();
            Produto produto = produtoDAO.buscarPorId(produtoId);

            request.setAttribute("produto", produto);
            request.setAttribute("erro",
                    "Informe o nome da conquista.");

            return "/WEB-INF/views/formAchievement.jsp";
        }

        try {

            int produtoId = Integer.parseInt(produtoIdTexto);

            Achievement achievement = new Achievement();

            achievement.setProdutoId(produtoId);
            achievement.setNome(nome.trim());
            achievement.setDescricao(
                    descricao == null ? "" : descricao.trim());

            boolean desbloqueada = "true".equals(desbloqueadaTexto);
            achievement.setDesbloqueada(desbloqueada);

            if (desbloqueada) {

                if (dataTexto == null || dataTexto.trim().isEmpty()) {

                	ProdutoDAO produtoDAO = new ProdutoDAO();
                	Produto produto = produtoDAO.buscarPorId(produtoId);

                	request.setAttribute("produto", produto);
                	request.setAttribute("achievement", achievement);
                	if (idTexto != null && !idTexto.trim().isEmpty()) {
                	    achievement.setId(Integer.parseInt(idTexto));
                	}
                	request.setAttribute("erro",
                	        "Informe a data em que a conquista foi desbloqueada.");

                	return "/WEB-INF/views/formAchievement.jsp";
                }

                achievement.setDataDesbloqueio(Date.valueOf(dataTexto));

            } else {

                achievement.setDataDesbloqueio(null);

            }

            AchievementDAO dao = new AchievementDAO();

            if (idTexto != null && !idTexto.trim().isEmpty()) {

                achievement.setId(Integer.parseInt(idTexto));
                dao.atualizar(achievement);

            } else {

                dao.inserir(achievement);

            }

            return "redirect:FrontController?acao=listarAchievements&produtoId="
                    + produtoId;

        } catch (NumberFormatException e) {

            if (produtoIdTexto != null && !produtoIdTexto.trim().isEmpty()) {

                int produtoId = Integer.parseInt(produtoIdTexto);

                ProdutoDAO produtoDAO = new ProdutoDAO();
                Produto produto = produtoDAO.buscarPorId(produtoId);

                request.setAttribute("produto", produto);
            }

            request.setAttribute("erro",
                    "Informe identificadores válidos.");

            return "/WEB-INF/views/formAchievement.jsp";

        } catch (IllegalArgumentException e) {

            int produtoId = Integer.parseInt(produtoIdTexto);

            Achievement achievement = new Achievement();

            achievement.setProdutoId(produtoId);
            achievement.setNome(nome);
            achievement.setDescricao(descricao);
            achievement.setDesbloqueada("true".equals(desbloqueadaTexto));

            if (idTexto != null && !idTexto.trim().isEmpty()) {
                achievement.setId(Integer.parseInt(idTexto));
            }

            ProdutoDAO produtoDAO = new ProdutoDAO();
            Produto produto = produtoDAO.buscarPorId(produtoId);

            request.setAttribute("produto", produto);
            request.setAttribute("achievement", achievement);
            request.setAttribute("erro",
                    "Informe uma data de desbloqueio válida.");

            return "/WEB-INF/views/formAchievement.jsp";
        }
    }
}
