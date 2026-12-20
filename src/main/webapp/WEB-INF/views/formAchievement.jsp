
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GameBalcony - Cadastro de Achievement</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
</head>

<body>

    <header>
        <h1>GameBalcony</h1>
        <p>Cadastro de achievements</p>
    </header>

    <main class="container">

        <h2>
            <c:choose>
                <c:when test="${not empty achievement}">
                    Editar conquista
                </c:when>
                <c:otherwise>
                    Nova conquista
                </c:otherwise>
            </c:choose>
        </h2>

        <p>
            Jogo:
            <strong><c:out value="${produto.nome}"/></strong>
        </p>

        <c:if test="${not empty erro}">
            <p class="erro"><c:out value="${erro}"/></p>
        </c:if>

        <form action="${pageContext.request.contextPath}/FrontController"
              method="post">

            <input type="hidden" name="acao" value="salvarAchievement">

            <input type="hidden" name="produtoId"
                   value="${produto.id}">

            <c:if test="${not empty achievement}">
                <input type="hidden" name="id"
                       value="${achievement.id}">
            </c:if>

            <label for="nome">Nome da conquista:</label>
            <input type="text" id="nome" name="nome"
                   value="<c:out value='${achievement.nome}'/>"
                   maxlength="100" required>

            <label for="descricao">Descrição:</label>
            <input type="text" id="descricao" name="descricao"
                   value="<c:out value='${achievement.descricao}'/>"
                   maxlength="500">

            <label for="desbloqueada">Estado:</label>
            <select id="desbloqueada" name="desbloqueada" required>
                <option value="false"
                    ${empty achievement or not achievement.desbloqueada ? 'selected' : ''}>
                    Bloqueada
                </option>

                <option value="true"
                    ${not empty achievement and achievement.desbloqueada ? 'selected' : ''}>
                    Desbloqueada
                </option>
            </select>

            <label for="dataDesbloqueio">Data de desbloqueio:</label>
            <input type="date" id="dataDesbloqueio"
                   name="dataDesbloqueio"
                   value="${achievement.dataDesbloqueio}">

            <button type="submit">Salvar conquista</button>

        </form>

        <a href="${pageContext.request.contextPath}/FrontController?acao=listarAchievements&produtoId=${produto.id}">
            Voltar às conquistas
        </a>

    </main>

    <footer>
        <p>GameBalcony - Projeto acadêmico</p>
    </footer>

</body>
</html>
