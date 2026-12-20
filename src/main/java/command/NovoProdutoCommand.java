
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class NovoProdutoCommand implements Command {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        return "/WEB-INF/views/formProduto.jsp";
    }
}
