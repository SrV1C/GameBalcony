
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AchievementDAO;
import model.Achievement;

public class ExcluirAchievementCommand implements Command {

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

        int produtoId = achievement.getProdutoId();

        dao.excluir(id);

        return "redirect:FrontController?acao=listarAchievements&produtoId="
                + produtoId;
    }
}
