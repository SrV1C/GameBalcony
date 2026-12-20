
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.AchievementDAO;
import dao.ProdutoDAO;
import model.Produto;

public class ListarAchievementsCommand implements Command {

    @Override
    public String executar(HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String produtoIdTexto = request.getParameter("produtoId");

        if (produtoIdTexto == null || produtoIdTexto.trim().isEmpty()) {
            return "redirect:FrontController?acao=listar";
        }

        int produtoId = Integer.parseInt(produtoIdTexto);

        AchievementDAO dao = new AchievementDAO();
        ProdutoDAO produtoDAO = new ProdutoDAO();

        request.setAttribute("achievements",
                dao.listarPorProduto(produtoId));

        Produto produto = produtoDAO.buscarPorId(produtoId);

        if (produto == null) {
            return "redirect:FrontController?acao=listar";
        }

        request.setAttribute("produto", produto);

        return "/WEB-INF/views/listaAchievements.jsp";
    }
}
