document.addEventListener("DOMContentLoaded", function () {

    const emails = [];
    const mensagens=[];

    const enviarButton = document.getElementById("enviar");
    const emailsButton = document.getElementById("emails");
    const emailContainer = document.getElementById("emailContainer");
    const emailList = document.getElementById("emailList");
    const mensagemList = document.getElementById("mensagemList");

    enviarButton.addEventListener("click", function () {
        const emailInput = document.getElementById("email");
        const email = emailInput.value;

        const mensagemInput = document.getElementById("mensagem");
        const mensagem = mensagemInput.value;

        if (email) {
            emails.push(email);
            console.log("E-mail:", email);
        } else {
            console.log("Por favor, insira um endereço de email válido.");
        }
        if (mensagem) {
            mensagens.push(mensagem);
            console.log("Mensagem:", mensagem);
        } else {
            console.log("Por favor, insira uma mensagem válida.");
        }
    });

    emailsButton.addEventListener("click", function () {
        // Limpa a tabela de emails
        emailList.innerHTML = "";
        mensagemList.innerHTML="";

        // Preenche a tabela com os emails armazenados
        emails.forEach((email) => {
            const row = document.createElement("tr");
            const emailCell = document.createElement("td");
            emailCell.textContent = email;
            row.appendChild(emailCell);
            emailList.appendChild(row);
        });
        mensagens.forEach((mensagem) => {
            const row = document.createElement("tr");
            const mensagemCell = document.createElement("td");
            mensagemCell.textContent = mensagem;
            row.appendChild(mensagemCell);
            mensagemList.appendChild(row);
        });

        // Exibe o container de emails
        emailContainer.style.display = "block";

    });
});
