
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProdutoDAO;
import model.Produto;

public class EditarProdutoCommand implements Command {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        String idTexto = request.getParameter("id");

        if (idTexto == null || idTexto.trim().isEmpty()) {
            return "redirect:FrontController?acao=listar";
        }

        int id = Integer.parseInt(idTexto);

        ProdutoDAO dao = new ProdutoDAO();

        Produto produto = dao.buscarPorId(id);

        if (produto == null) {
            request.setAttribute("erro", "Produto não encontrado.");
            return "/WEB-INF/views/listaProdutos.jsp";
        }

        request.setAttribute("produto", produto);

        return "/WEB-INF/views/formProduto.jsp";
    }
}
