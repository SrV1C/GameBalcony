
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProdutoDAO;

public class ListarProdutosCommand implements Command {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        ProdutoDAO dao = new ProdutoDAO();

        request.setAttribute("produtos", dao.listar());

        return "/WEB-INF/views/listaProdutos.jsp";
    }
}
