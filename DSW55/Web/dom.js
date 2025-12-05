let titulo = document.getElementById('esp');

titulo.className='destaque';
let item = document.querySelector('li.normal');
item.className='selecao';
function teste() {
    let elementos = [...document.getElementsByClassName('normal')];
    elementos.forEach(function (e) {
        e.className='destaque';
    }); 
let tagsLi = [...document.getElementsByTagName('li')];
tagsLi.forEach(function(e) {
    e.innerHTML='teste';
});
let els = [...document.querySelectorAll('li.destaque')];
console.log(els[0]);
}