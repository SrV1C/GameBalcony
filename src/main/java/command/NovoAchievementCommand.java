
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProdutoDAO;
import model.Produto;

public class NovoAchievementCommand implements Command {

    @Override
    public String executar(HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String produtoIdTexto = request.getParameter("produtoId");

        if (produtoIdTexto == null || produtoIdTexto.trim().isEmpty()) {
            return "redirect:FrontController?acao=listar";
        }

        int produtoId = Integer.parseInt(produtoIdTexto);

        ProdutoDAO dao = new ProdutoDAO();
        Produto produto = dao.buscarPorId(produtoId);

        if (produto == null) {
            return "redirect:FrontController?acao=listar";
        }

        request.setAttribute("produto", produto);

        return "/WEB-INF/views/formAchievement.jsp";
    }
}
