
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProdutoDAO;

public class ExcluirProdutoCommand implements Command {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        String idTexto = request.getParameter("id");

        if (idTexto == null || idTexto.trim().isEmpty()) {
            return "redirect:FrontController?acao=listar";
        }

        int id = Integer.parseInt(idTexto);

        ProdutoDAO dao = new ProdutoDAO();

        dao.excluir(id);

        return "redirect:FrontController?acao=listar";
    }
}
