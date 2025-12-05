const h1 = document.createElement('h1');
h1.textContent = 'Título da budega';

const li = document.createElement('li');
li.textContent = 'vespa';

const li2 = document.createElement('li');
li2.textContent = 'hamil';

const li3 = document.createElement('li');
li3.textContent = 'ham';

const li4 = document.createElement('li');
li4.textContent = 'ves';

const li5 = document.createElement('li');
li5.textContent = 'patrao on';

const div = document.createElement('ul');
div.appendChild(h1);
div.appendChild(li);
div.appendChild(li2);
div.appendChild(li3);
h1.textContent ="Título da Budega " + (div.childNodes.length-1);

function add(){
    div.appendChild(li5);
    div.insertBefore(li4,li);
    h1.textContent ="Título da Budega " +(div.childNodes.length-1);
}

document.body.appendChild(div);


function trade(){
    let elementos = [...document.getElementsByTagName('li')];
    elementos.forEach(function (e) {
        e.className='tomaa';
    });
}