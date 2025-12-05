const h1 = document.createElement('h1');
h1.textContent = 'Titulo Teste';
const p = document.createElement('p');
p.textContent = 'Olá';

const div = document.createElement('div');
div.appendChild(h1);
div.appendChild(p);

document.body.appendChild(div);
