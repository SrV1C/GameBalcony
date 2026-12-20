
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AchievementDAO;
import dao.ProdutoDAO;
import model.Achievement;
import model.Produto;

public class EditarAchievementCommand implements Command {

    @Override
    public String executar(HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String idTexto = request.getParameter("id");

        if (idTexto == null || idTexto.trim().isEmpty()) {
            return "redirect:FrontController?acao=listar";
        }

        int id = Integer.parseInt(idTexto);

        AchievementDAO dao = new AchievementDAO();
        Achievement achievement = dao.buscarPorId(id);

        if (achievement == null) {
            return "redirect:FrontController?acao=listar";
        }

        ProdutoDAO produtoDAO = new ProdutoDAO();
        Produto produto = produtoDAO.buscarPorId(
                achievement.getProdutoId());

        if (produto == null) {
            return "redirect:FrontController?acao=listar";
        }

        request.setAttribute("achievement", achievement);
        request.setAttribute("produto", produto);

        return "/WEB-INF/views/formAchievement.jsp";
    }
}
