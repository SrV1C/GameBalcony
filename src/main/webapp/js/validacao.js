
function validarProduto() {

    const nome = document.getElementById("nome").value.trim();
    const preco = document.getElementById("preco").value.trim();
    const estoque = document.getElementById("estoque").value.trim();

    if (nome === "" || preco === "" || estoque === "") {
        alert("Preencha todos os campos.");
        return false;
    }

    if (nome.length > 100) {
        alert("O nome do jogo deve ter no máximo 100 caracteres.");
        return false;
    }

    const valorPreco = Number(preco);
    const valorEstoque = Number(estoque);

    if (!Number.isFinite(valorPreco) || valorPreco < 0) {
        alert("Informe um preço válido e não negativo.");
        return false;
    }

    if (!Number.isInteger(valorEstoque) || valorEstoque < 0) {
        alert("O estoque deve ser um número inteiro não negativo.");
        return false;
    }

    return true;
}
