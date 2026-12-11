const formulario = document.getElementById("formulario");
const campoIdade = document.getElementById("idade");
const resultado = document.getElementById("resultado");

formulario.addEventListener("submit", async (evento) => {
    evento.preventDefault();

    const idade = campoIdade.value;

    if (idade === "") {
        mostrarResultado("Digite uma idade.", "erro");
        return;
    }

    try {
        const resposta = await fetch(`/api/maioridade?idade=${idade}`);

        if (!resposta.ok) {
            mostrarResultado("Erro ao verificar a idade.", "erro");
            return;
        }

        const dados = await resposta.json();

        if (dados.maiorDeIdade) {
            mostrarResultado("Sim, é maior de idade", "sim");
        } else {
            mostrarResultado("Não", "nao");
        }
    } catch (erro) {
        mostrarResultado("Não foi possível conectar com a API.", "erro");
    }
});

function mostrarResultado(texto, tipo) {
    resultado.textContent = texto;
    resultado.className = tipo;
}
