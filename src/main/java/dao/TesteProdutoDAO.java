
package dao;

import model.Produto;

public class TesteProdutoDAO {

    public static void main(String[] args) {

        ProdutoDAO dao = new ProdutoDAO();

        try {

            // 1. Criar produto de teste
            Produto produto = new Produto();

            produto.setNome("The Witcher 3");
            produto.setPreco(99.90);
            produto.setTempoJogado(10);

            dao.inserir(produto);

            System.out.println("Produto cadastrado!");
            System.out.println("ID gerado: " + produto.getId());

            // 2. Buscar produto pelo ID
            Produto encontrado = dao.buscarPorId(produto.getId());

            if (encontrado != null) {
                System.out.println("Produto encontrado: " + encontrado.getNome());
                System.out.println("Preço: R$ " + encontrado.getPreco());
                System.out.println("Estoque: " + encontrado.getTempoJogado());
            }

            // 3. Excluir produto de teste
            dao.excluir(produto.getId());

            System.out.println("Produto de teste excluído!");
            System.out.println("Teste concluído com sucesso!");

        } catch (Exception e) {

            System.out.println("Ocorreu um erro durante o teste:");
            e.printStackTrace();

        }
    }
}
