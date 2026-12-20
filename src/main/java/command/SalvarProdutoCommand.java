
package command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.ProdutoDAO;
import model.Produto;

public class SalvarProdutoCommand implements Command {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        String nome = request.getParameter("nome");
        String precoTexto = request.getParameter("preco");
        String tempoJogadoTexto = request.getParameter("tempoJogado");
        String idTexto = request.getParameter("id");
        String imagem = request.getParameter("imagem");
        String genero = request.getParameter("genero");
        String status = request.getParameter("status");

        Produto produto = new Produto();

        if (nome != null) {
            produto.setNome(nome.trim());
        }

        if (imagem != null) {
            produto.setImagem(imagem.trim());
        }

        if (genero != null) {
            produto.setGenero(genero.trim());
        }

        if (status != null) {
            produto.setStatus(status.trim());
        }

        request.setAttribute("produto", produto);

        if (nome == null || nome.trim().isEmpty()
                || precoTexto == null || precoTexto.trim().isEmpty()
                || tempoJogadoTexto == null || tempoJogadoTexto.trim().isEmpty()) {

            request.setAttribute("erro", "Preencha todos os campos obrigatórios.");
            return "/WEB-INF/views/formProduto.jsp";
        }

        if (nome.trim().length() > 100) {
            request.setAttribute("erro", "O nome deve ter no máximo 100 caracteres.");
            return "/WEB-INF/views/formProduto.jsp";
        }

        if (imagem != null && imagem.trim().length() > 500) {
            request.setAttribute("erro",
                "O endereço da imagem deve ter no máximo 500 caracteres.");
            return "/WEB-INF/views/formProduto.jsp";
        }

        try {

            double preco = Double.parseDouble(
                precoTexto.trim().replace(",", ".")
            );

            double tempoJogado = Double.parseDouble(
            	    tempoJogadoTexto.trim().replace(",", ".")
            	);

            if (preco < 0 || tempoJogado < 0) {
                request.setAttribute("erro",
                    "Preço e estoque não podem ser negativos.");
                return "/WEB-INF/views/formProduto.jsp";
            }

            produto.setPreco(preco);
            produto.setTempoJogado(tempoJogado);

            ProdutoDAO dao = new ProdutoDAO();

            if (idTexto != null && !idTexto.trim().isEmpty()) {

                int id = Integer.parseInt(idTexto);
                produto.setId(id);

                dao.atualizar(produto);

            } else {

                dao.inserir(produto);

            }

            return "redirect:FrontController?acao=listar";

        } catch (NumberFormatException e) {

            request.setAttribute("erro",
                "Informe um preço e um estoque válidos.");

            return "/WEB-INF/views/formProduto.jsp";
        }
    }
}
