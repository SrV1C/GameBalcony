
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GameBalcony - Achievements</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

    <header>
        <h1>GameBalcony</h1>
        <p>Achievements do seu jogo</p>
    </header>

    <main class="container">

        <h2>
            Achievements - <c:out value="${produto.nome}"/>
        </h2>

        <a class="botao"
           href="${pageContext.request.contextPath}/FrontController?acao=novoAchievement&produtoId=${produto.id}">
            + Nova conquista
        </a>

        <section class="achievements-lista">

            <c:forEach var="achievement" items="${achievements}">

                <article class="achievement-card">

                    <h3>
                        <c:out value="${achievement.nome}"/>
                    </h3>

                    <p>
                        <c:out value="${achievement.descricao}"/>
                    </p>

                    <c:choose>
                        <c:when test="${achievement.desbloqueada}">
                            <span class="achievement-desbloqueada">
                                Desbloqueada
                            </span>
                        </c:when>

                        <c:otherwise>
                            <span class="achievement-bloqueada">
                                Bloqueada
                            </span>
                        </c:otherwise>
                    </c:choose>

                    <c:if test="${not empty achievement.dataDesbloqueio}">
                        <p>
                            Data de desbloqueio:
                            <c:out value="${achievement.dataDesbloqueio}"/>
                        </p>
                    </c:if>

                    <div class="produto-acoes">

                        <a class="acao-editar"
                           href="${pageContext.request.contextPath}/FrontController?acao=editarAchievement&id=${achievement.id}">
                            Editar
                        </a>

                        <a class="acao-excluir"
                           href="${pageContext.request.contextPath}/FrontController?acao=excluirAchievement&id=${achievement.id}"
                           onclick="return confirm('Deseja realmente excluir esta conquista?')">
                            Excluir
                        </a>

                    </div>

                </article>

            </c:forEach>

        </section>

        <c:if test="${empty achievements}">
            <p class="catalogo-vazio">
                Nenhuma conquista cadastrada para este jogo.
            </p>
        </c:if>

        <a href="${pageContext.request.contextPath}/FrontController?acao=listar">
            Voltar ao catálogo
        </a>

    </main>

    <footer>
        <p>GameBalcony - Projeto acadêmico</p>
        <p>Usuários online: ${applicationScope.usuariosOnline}</p>
    </footer>

</body>
</html>
