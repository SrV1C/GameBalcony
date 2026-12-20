
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="helper.ViewHelper" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GameBalcony - Jogos</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

    <header>
        <h1>GameBalcony</h1>
        <p>Seu catálogo de jogos digitais</p>
    </header>

    <main class="container">

        <h2>Catálogo de Jogos</h2>

        <a class="botao" href="${pageContext.request.contextPath}/FrontController?acao=novo">
            + Cadastrar jogo
        </a>

        <c:if test="${not empty erro}">
            <p class="erro"><c:out value="${erro}"/></p>
        </c:if>

        <section class="catalogo">

            <c:forEach var="produto" items="${produtos}">

                <article class="produto-card">

                    <div class="produto-imagem">

                        <c:choose>
                            <c:when test="${not empty produto.imagem}">
                                <img
                                    src="<c:out value='${produto.imagem}'/>"
                                    alt="Capa de <c:out value='${produto.nome}'/>"
                                    onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';">

                                <div class="capa-placeholder" style="display: none;">
                                    Imagem indisponível
                                </div>
                            </c:when>

                            <c:otherwise>
                                <div class="capa-placeholder">
                                    Capa não cadastrada
                                </div>
                            </c:otherwise>
                        </c:choose>

                    </div>

                    <div class="produto-info">

                        <h3>
                            <c:out value="${produto.nome}"/>
                        </h3>

                        <p class="produto-preco">
                            <%= ViewHelper.formatarPreco(((model.Produto) pageContext.findAttribute("produto")).getPreco()) %>
                        </p>

                        <p class="produto-tempo">
                            Tempo jogado: <c:out value="${produto.tempoJogado}"/> horas
                        </p>
                        <p class="produto-genero">
    Gênero: <c:out value="${produto.genero}"/>
</p>

<p class="produto-status">
    Status: <c:out value="${produto.status}"/>
</p>

                        <div class="produto-acoes">

                            <a class="acao-editar"
                               href="${pageContext.request.contextPath}/FrontController?acao=editar&id=${produto.id}">
                                Editar
                            </a>
                            
                            <a class="acao-achievements"
   href="${pageContext.request.contextPath}/FrontController?acao=listarAchievements&produtoId=${produto.id}">
    Achievements
</a>

                            <a class="acao-excluir"
                               href="${pageContext.request.contextPath}/FrontController?acao=excluir&id=${produto.id}"
                               onclick="return confirm('Deseja realmente excluir este jogo?')">
                                Excluir
                            </a>

                        </div>

                    </div>

                </article>

            </c:forEach>

        </section>

        <c:if test="${empty produtos}">
            <p class="catalogo-vazio">Nenhum jogo cadastrado.</p>
        </c:if>

    </main>

    <footer>
        <p>GameBalcony - Projeto acadêmico</p>
        <p>Usuários online: ${applicationScope.usuariosOnline}</p>
    </footer>

</body>
</html>
