const div1 = document.createElement('div');
div1.textContent= "1";
const div2 = document.createElement('div');
div2.textContent= "2";
const div3 = document.createElement('div');
div3.textContent= "3";
const div4 = document.createElement('div');
div4.textContent= "4";

const div = document.createElement('raiz');

div.appendChild(div1);
div1.appendChild(div2);
div2.appendChild(div3);
div3.appendChild(div4);

document.body.appendChild(div);

let elementoInterno;
const elementos = div.querySelectorAll('*'); 


elementos.forEach(elemento => {
    if (elemento !== div && elemento.contains(div4)) {
        elementoInterno = elemento;
    }
});


let elementoRaiz = elementoInterno;
while (elementoRaiz.parentElement !== null) {
    elementoRaiz = elementoRaiz.parentElement;
}

console.log("Elemento Interno:", elementoInterno);
console.log("Elemento Raiz:", elementoRaiz);