
// =====================================
// CONFIGURAÇÕES E ARMAZENAMENTO
// =====================================

let jogos = JSON.parse(localStorage.getItem("gamebalcony_jogos")) || [];

function salvarJogos() {
    localStorage.setItem("gamebalcony_jogos", JSON.stringify(jogos));
}

// Evita que textos digitados sejam interpretados como HTML.
function escaparHTML(texto) {
    return String(texto ?? "").replace(/[&<>"']/g, caractere => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[caractere]);
}

// =====================================
// EXIBIÇÃO DO CATÁLOGO
// =====================================

function mostrarJogos() {

    const lista = document.getElementById("listaJogos");
    const busca = document.getElementById("busca").value.toLowerCase();
    const genero = document.getElementById("filtroGenero").value;

    const filtrados = jogos.filter(jogo => {
        return jogo.nome.toLowerCase().includes(busca) &&
               (!genero || jogo.genero === genero);
    });

    lista.innerHTML = "";

    if (filtrados.length === 0) {
        lista.innerHTML = "<p id='mensagemVazia'>Nenhum jogo encontrado.</p>";
        return;
    }

    filtrados.forEach(jogo => {

        const card = document.createElement("article");
        card.className = "card-jogo";

        const imagem = jogo.imagem
            ? escaparHTML(jogo.imagem)
            : "";

        card.innerHTML = `
            <div class="card-imagem">
                <img
                    src="${imagem}"
                    alt="${escaparHTML(jogo.nome)}"
                    onerror="this.style.display='none'"
                >
            </div>

            <div class="card-conteudo">

                <h3>${escaparHTML(jogo.nome)}</h3>

                <p class="card-info">
                    Gênero: ${escaparHTML(jogo.genero)}
                </p>

                <p class="card-info">
                    Preço: R$ ${Number(jogo.preco).toFixed(2)}
                </p>

                <p class="card-info">
                    Tempo jogado: ${Number(jogo.tempo).toFixed(1)} horas
                </p>

                <span class="card-status">
                    ${escaparHTML(jogo.status)}
                </span>

                <div class="card-acoes">

                    <button data-acao="editar" data-id="${jogo.id}">
                        Editar
                    </button>

                    <button data-acao="conquistas" data-id="${jogo.id}">
                        Achievements
                    </button>

                    <button data-acao="excluir" data-id="${jogo.id}">
                        Excluir
                    </button>

                </div>
            </div>
        `;

        lista.appendChild(card);
    });
}

// =====================================
// CADASTRO DE JOGOS
// =====================================

function novoJogo() {

    const nome = prompt("Nome do jogo:");

    if (nome === null) return;

    if (!nome.trim()) {
        alert("O nome do jogo é obrigatório.");
        return;
    }

    const precoTexto = prompt("Preço do jogo (R$):", "0");

    if (precoTexto === null) return;

    const preco = Number(precoTexto.replace(",", "."));

    if (!Number.isFinite(preco) || preco < 0) {
        alert("Informe um preço válido.");
        return;
    }

    const tempoTexto = prompt("Tempo jogado em horas:", "0");

    if (tempoTexto === null) return;

    const tempo = Number(tempoTexto.replace(",", "."));

    if (!Number.isFinite(tempo) || tempo < 0) {
        alert("Informe um tempo válido.");
        return;
    }

    const imagem = prompt("Endereço da imagem do jogo (URL):", "");

    if (imagem === null) return;

    const genero = prompt(
        "Gênero do jogo:\nAção, Aventura, RPG, Terror, FPS, Corrida, Estratégia, Esportes, Simulação ou Outro",
        "Aventura"
    );

    if (genero === null) return;

    const status = prompt(
        "Status:\nNão iniciado, Jogando, Concluído ou Abandonado",
        "Não iniciado"
    );

    if (status === null) return;

    const generosValidos = [
        "Ação", "Aventura", "RPG", "Terror", "FPS",
        "Corrida", "Estratégia", "Esportes", "Simulação", "Outro"
    ];

    const statusValidos = [
        "Não iniciado", "Jogando", "Concluído", "Abandonado"
    ];

    if (!generosValidos.includes(genero.trim()) ||
        !statusValidos.includes(status.trim())) {
        alert("Gênero ou status inválido.");
        return;
    }

    const jogo = {
        id: Date.now(),
        nome: nome.trim(),
        preco,
        tempo,
        imagem: imagem.trim(),
        genero: genero.trim(),
        status: status.trim(),
        achievements: []
    };

    jogos.push(jogo);

    salvarJogos();
    mostrarJogos();

    alert("Jogo cadastrado com sucesso!");
}

// =====================================
// EDIÇÃO DE JOGOS
// =====================================

function editarJogo(id) {

    const jogo = jogos.find(item => item.id === id);

    if (!jogo) return;

    const nome = prompt("Nome do jogo:", jogo.nome);

    if (nome === null) return;

    if (!nome.trim()) {
        alert("O nome é obrigatório.");
        return;
    }

    const precoTexto = prompt("Preço:", jogo.preco);

    if (precoTexto === null) return;

    const preco = Number(precoTexto.replace(",", "."));

    if (!Number.isFinite(preco) || preco < 0) {
        alert("Preço inválido.");
        return;
    }

    const tempoTexto = prompt("Tempo jogado em horas:", jogo.tempo);

    if (tempoTexto === null) return;

    const tempo = Number(tempoTexto.replace(",", "."));

    if (!Number.isFinite(tempo) || tempo < 0) {
        alert("Tempo inválido.");
        return;
    }

    const imagem = prompt("URL da imagem:", jogo.imagem);

    if (imagem === null) return;

    const genero = prompt(
        "Gênero:",
        jogo.genero
    );

    if (genero === null) return;

    const status = prompt(
        "Status:",
        jogo.status
    );

    if (status === null) return;

    const generosValidos = [
        "Ação", "Aventura", "RPG", "Terror", "FPS",
        "Corrida", "Estratégia", "Esportes", "Simulação", "Outro"
    ];

    const statusValidos = [
        "Não iniciado", "Jogando", "Concluído", "Abandonado"
    ];

    if (!generosValidos.includes(genero.trim()) ||
        !statusValidos.includes(status.trim())) {
        alert("Gênero ou status inválido.");
        return;
    }

    jogo.nome = nome.trim();
    jogo.preco = preco;
    jogo.tempo = tempo;
    jogo.imagem = imagem.trim();
    jogo.genero = genero.trim();
    jogo.status = status.trim();

    salvarJogos();
    mostrarJogos();

    alert("Jogo atualizado com sucesso!");
}

// =====================================
// EXCLUSÃO DE JOGOS
// =====================================

function excluirJogo(id) {

    const jogo = jogos.find(item => item.id === id);

    if (!jogo) return;

    const confirmar = confirm(
        `Deseja realmente excluir ${jogo.nome} e suas conquistas?`
    );

    if (!confirmar) return;

    jogos = jogos.filter(item => item.id !== id);

    salvarJogos();
    mostrarJogos();

    alert("Jogo excluído com sucesso!");
}

// =====================================
// EVENTOS DA PÁGINA
// =====================================

document.getElementById("btnNovoJogo")
    .addEventListener("click", novoJogo);

document.getElementById("busca")
    .addEventListener("input", mostrarJogos);

document.getElementById("filtroGenero")
    .addEventListener("change", mostrarJogos);

document.getElementById("listaJogos")
    .addEventListener("click", function(event) {

        const botao = event.target.closest("button[data-acao]");

        if (!botao) return;

        const id = Number(botao.dataset.id);
        const acao = botao.dataset.acao;

        if (acao === "editar") editarJogo(id);
        if (acao === "excluir") excluirJogo(id);
        if (acao === "conquistas") gerenciarConquistas(id);
    });

// =====================================
// INICIALIZAÇÃO
// =====================================

mostrarJogos();

// =====================================
// GERENCIAMENTO DE ACHIEVEMENTS
// =====================================

function gerenciarConquistas(id) {

    const jogo = jogos.find(item => item.id === id);

    if (!jogo) return;

    if (!Array.isArray(jogo.achievements)) {
        jogo.achievements = [];
    }

    let continuar = true;

    while (continuar) {

        const lista = jogo.achievements.map((a, i) => {
            return `${i + 1}. ${a.nome} - ${
                a.desbloqueada ? "Desbloqueada" : "Não desbloqueada"
            }`;
        }).join("\n");

        const opcao = prompt(
            `ACHIEVEMENTS — ${jogo.nome}\n\n` +
            `${lista || "Nenhuma conquista cadastrada."}\n\n` +
            "1 - Adicionar conquista\n" +
            "2 - Editar conquista\n" +
            "3 - Excluir conquista\n" +
            "4 - Voltar"
        );

        if (opcao === null || opcao === "4") {
            continuar = false;
            break;
        }

        // ADICIONAR

        if (opcao === "1") {

            const nome = prompt("Nome da conquista:");

            if (nome === null) continue;

            if (!nome.trim()) {
                alert("O nome é obrigatório.");
                continue;
            }

            const descricao = prompt("Descrição da conquista:");

            if (descricao === null) continue;

            const desbloqueada = confirm(
                "A conquista já foi desbloqueada?"
            );

            let data = "";

            if (desbloqueada) {

                data = prompt(
                    "Data do desbloqueio (AAAA-MM-DD):"
                );

                if (data === null) continue;

                if (!/^\d{4}-\d{2}-\d{2}$/.test(data) ||
                    Number.isNaN(Date.parse(data))) {
                    alert("Data inválida.");
                    continue;
                }
            }

            jogo.achievements.push({
                id: Date.now(),
                nome: nome.trim(),
                descricao: descricao.trim(),
                desbloqueada,
                data
            });

            salvarJogos();

            alert("Conquista cadastrada!");
        }

        // EDITAR

        else if (opcao === "2") {

            if (jogo.achievements.length === 0) {
                alert("Não há conquistas para editar.");
                continue;
            }

            const numero = Number(prompt(
                "Digite o número da conquista que deseja editar:\n\n" + lista
            ));

            const conquista = jogo.achievements[numero - 1];

            if (!conquista) {
                alert("Conquista não encontrada.");
                continue;
            }

            const nome = prompt("Nome:", conquista.nome);

            if (nome === null) continue;

            if (!nome.trim()) {
                alert("O nome é obrigatório.");
                continue;
            }

            const descricao = prompt(
                "Descrição:",
                conquista.descricao
            );

            if (descricao === null) continue;

            const desbloqueada = confirm(
                "A conquista está desbloqueada?\n\n" +
                "OK = Sim | Cancelar = Não"
            );

            let data = "";

            if (desbloqueada) {

                data = prompt(
                    "Data do desbloqueio (AAAA-MM-DD):",
                    conquista.data || ""
                );

                if (data === null) continue;

                if (!/^\d{4}-\d{2}-\d{2}$/.test(data) ||
                    Number.isNaN(Date.parse(data))) {
                    alert("Data inválida.");
                    continue;
                }
            }

            conquista.nome = nome.trim();
            conquista.descricao = descricao.trim();
            conquista.desbloqueada = desbloqueada;
            conquista.data = data;

            salvarJogos();

            alert("Conquista atualizada!");
        }

        // EXCLUIR

        else if (opcao === "3") {

            if (jogo.achievements.length === 0) {
                alert("Não há conquistas para excluir.");
                continue;
            }

            const numero = Number(prompt(
                "Digite o número da conquista que deseja excluir:\n\n" + lista
            ));

            const conquista = jogo.achievements[numero - 1];

            if (!conquista) {
                alert("Conquista não encontrada.");
                continue;
            }

            const confirmar = confirm(
                `Deseja excluir "${conquista.nome}"?`
            );

            if (!confirmar) continue;

            jogo.achievements.splice(numero - 1, 1);

            salvarJogos();

            alert("Conquista excluída!");
        }

        else {
            alert("Opção inválida.");
        }
    }
}
