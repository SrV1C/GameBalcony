
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="pt-BR">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>GameBalcony - Cadastro de Jogos</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css">
    <script src="${pageContext.request.contextPath}/js/validacao.js" defer></script>
</head>

<body>

    <header>
        <h1>GameBalcony</h1>
        <p>Seu catálogo de jogos digitais</p>
    </header>

    <main class="container">

        <h2>
            <c:choose>
                <c:when test="${not empty produto}">
                    Editar jogo
                </c:when>
                <c:otherwise>
                    Cadastrar novo jogo
                </c:otherwise>
            </c:choose>
        </h2>

        <c:if test="${not empty erro}">
            <p class="erro"><c:out value="${erro}"/></p>
        </c:if>

        <form action="${pageContext.request.contextPath}/FrontController"
              method="post"
              onsubmit="return validarProduto()">

            <c:choose>
                <c:when test="${not empty produto}">
                    <input type="hidden" name="acao" value="salvar">
                    <input type="hidden" name="id" value="${produto.id}">
                </c:when>
                <c:otherwise>
                    <input type="hidden" name="acao" value="salvar">
                </c:otherwise>
            </c:choose>

            <label for="nome">Nome do jogo:</label>
            <input type="text" id="nome" name="nome"
                   value="<c:out value='${produto.nome}'/>"
                   maxlength="100" required>

            <label for="preco">Preço (R$):</label>
            <input type="number" id="preco" name="preco"
                   value="${produto.preco}"
                   min="0" step="0.01" required>

            <label for="tempoJogado">Tempo jogado (horas):</label>
            <input type="number" id="tempoJogado" name="tempoJogado"
                   value="${produto.tempoJogado}"
                   min="0" step="0.01" required>
                   <label for="genero">Gênero:</label>
                   <select id="genero" name="genero" required>
                     <option value="">Selecione um gênero</option>
                     <option value="Ação" ${produto.genero == 'Ação' ? 'selected' : ''}>Ação</option>
                     <option value="Aventura" ${produto.genero == 'Aventura' ? 'selected' : ''}>Aventura</option>
                     <option value="RPG" ${produto.genero == 'RPG' ? 'selected' : ''}>RPG</option>
                     <option value="Terror" ${produto.genero == 'Terror' ? 'selected' : ''}>Terror</option>
                     <option value="FPS" ${produto.genero == 'FPS' ? 'selected' : ''}>FPS</option>
                     <option value="Corrida" ${produto.genero == 'Corrida' ? 'selected' : ''}>Corrida</option>
                     <option value="Estratégia" ${produto.genero == 'Estratégia' ? 'selected' : ''}>Estratégia</option>
                     <option value="Esportes" ${produto.genero == 'Esportes' ? 'selected' : ''}>Esportes</option>
                     <option value="Simulação" ${produto.genero == 'Simulação' ? 'selected' : ''}>Simulação</option>
                     <option value="Outro" ${produto.genero == 'Outro' ? 'selected' : ''}>Outro</option>
    </select>

                    <label for="status">Status:</label>
                    <select id="status" name="status" required>
                     <option value="">Selecione o status</option>
                     <option value="Não iniciado" ${produto.status == 'Não iniciado' ? 'selected' : ''}>Não iniciado</option>
                     <option value="Jogando" ${produto.status == 'Jogando' ? 'selected' : ''}>Jogando</option>
                     <option value="Concluído" ${produto.status == 'Concluído' ? 'selected' : ''}>Concluído</option>
                     <option value="Abandonado" ${produto.status == 'Abandonado' ? 'selected' : ''}>Abandonado</option>
    </select>

            <label for="imagem">Endereço da imagem (URL):</label>
            <input type="url" id="imagem" name="imagem"
                   value="<c:out value='${produto.imagem}'/>"
                   maxlength="500"
                   placeholder="https://exemplo.com/capa-do-jogo.jpg">

            <button type="submit">Salvar jogo</button>

        </form>

        <a href="${pageContext.request.contextPath}/FrontController?acao=listar">
            Voltar ao catálogo
        </a>

    </main>

    <footer>
        <p>GameBalcony - Projeto acadêmico</p>
    </footer>

</body>
</html>
