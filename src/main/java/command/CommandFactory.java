
package command;

public class CommandFactory {

    public static Command criarComando(String acao) {

        if (acao == null || acao.isEmpty()) {
            acao = "listar";
        }

        switch (acao) {

            case "listar":
                return new ListarProdutosCommand();

            case "novo":
                return new NovoProdutoCommand();

            case "salvar":
                return new SalvarProdutoCommand();

            case "editar":
                return new EditarProdutoCommand();

            case "excluir":
                return new ExcluirProdutoCommand();
            
            case "listarAchievements":

                return new ListarAchievementsCommand();

            case "novoAchievement":

                return new NovoAchievementCommand();

            case "editarAchievement":

                return new EditarAchievementCommand();

            case "salvarAchievement":

                return new SalvarAchievementCommand();

            case "excluirAchievement":

                return new ExcluirAchievementCommand();

            default:
                return new ListarProdutosCommand();
        }
    }
}
