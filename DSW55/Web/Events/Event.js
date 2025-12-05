function btnClicado() {
    console.log("ó a graxa véia");
   
}
let i = 0;


function alterText(event) {
    const botao = event.currentTarget;
    const p = document.querySelector('p');
    p.textContent ="texto alterado pela fnct event listener!"+i;
    botao.removeEventListener('click', alterText);
    i= i+1;
}
function mostrarAlerta(evento){
    console.log(evento.target);
    console.log(evento.currentTarget);
}

const btn = document.querySelector('button');
//btn.addEventListener('click',btnClicado);
btn.addEventListener('click',alterText);

const detalhe= document.querySelector(".alerta");
detalhe.addEventListener('click',mostrarAlerta);