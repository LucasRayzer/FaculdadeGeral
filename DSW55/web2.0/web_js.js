document.addEventListener("DOMContentLoaded", function () {
    event.preventDefault(); // Evita o envio do formulário
    
    // Pega os valores do formulário
    var name = document.getElementById("name").value;
    var email = document.getElementById("email").value;
    var message = document.getElementById("message").value;
    
    // Exibe as informações na tela
    var contactInfo = "Nome: " + name + "<br>Email: " + email + "<br>Mensagem: " + message;
    document.getElementById("contact").innerHTML = "<h2>Contato</h2>" + contactInfo;
    
    // Adiciona as informações à lista
    var listItem = document.createElement("li");
    listItem.innerHTML = contactInfo;
    document.getElementById("contact-info").appendChild(listItem);
    
    // Remove o link de enviar
    document.getElementById("submit-link").style.display = "none";
  

    // Mostrar itens enviados
    document.getElementById("show-button").addEventListener("click", function() {
    document.getElementById("contact-list").style.display = "block";
  });
});