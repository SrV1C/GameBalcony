
package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import command.Command;
import command.CommandFactory;

@WebServlet("/FrontController")
public class FrontController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String acao = request.getParameter("acao");

        try {

            Command comando = CommandFactory.criarComando(acao);

            String destino = comando.executar(request, response);

            if (destino.startsWith("redirect:")) {

                String caminho = destino.substring("redirect:".length());

                response.sendRedirect(
                    request.getContextPath() + "/" + caminho
                );

            } else {

                request.getRequestDispatcher(destino).forward(request, response);

            }

        } catch (Exception e) {

            throw new ServletException("Erro ao executar a ação solicitada.", e);

        }
    }
}
