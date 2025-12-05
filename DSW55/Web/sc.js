console.log('Salve piranhas');
console.log(typeof true);
console.log((100).toFixed(2))
console.log(('55DSW').replace('W','X'))
let idade = 22;
let cerveja = 0
let suco =0;
let temSede = true;
let adulto = idade > 17;
if(temSede&&adulto){
    cerveja++;
}else{
    suco++;
}

function ola(msg) {
    console.log(msg);
}

ola ('msg 1');
ola('msg 2');
ola('msg 3');

function imprimirTexto(msg, qtd){
    for(let i= 0; i<qtd; i++){
        console.log(msg);
        
    }
    let i = 4
    ;
    console.log('o valor de i é :' + i);

}
imprimirTexto('oi ', 3);

let obj = {};
valor = 'guasca'
obj.propriedade = 10;
obj["propriedade2"]  = valor;

Object.assign(obj,{
    propriedade3:'teste',
    propriedade4:100
});

let persona = {
    nome:"ana silva",
    cpf: "119.415.789-00",
    endereco:{
        rua:"Getulio vargas",
        numero: "123",
        bairro:"bela guasca"
    }

};

console.log(Object.keys(obj));
console.log(Object.entries(obj));
console.log(Object.values(obj));

console.log(Object.keys(persona));
//percorrendo todos os objetos
for(let propriedade in obj){
    console.log(obj[propriedade]);
}
//converter pra string usando JSON
console.log(JSON.stringify(obj));

//declarando arrays
let vetor = [];
let alunos= ["A","B","C"];
alunos[3] = 'D';

console.log(alunos);
console.log(alunos.length);

console.log(alunos.indexOf('D'));

alunos.forEach(function (alunos){
    console.log(alunos);
});

//adição no array, primeiro é o index, segundo é o elemento a ser removido, se n adiciono o nome, ele remove o elemento
alunos.splice(2,1,'Guascaa')
console.log(alunos);
alunos.splice(4,1,'Guerimbo')
console.log(alunos);


//checando se tem algum valor, ou seja, aplicando filtro
console.log(alunos.filter(function(e){
    return e.startsWith('Gu');
}));

//sort 
const a = {
    nome:"ANA"

}

const b = {
    nome: "Betao"

}

const c= {
    nome:"Carla"
}

let lista = [a,c,b]

console.log(lista);

lista.sort (function (a,b){
    if(a.nome === b.nome){
        return 0;
    }
    if (typeof a=== typeof b){
        return a.nome <b.nome ? -1: 1;

    }
    return typeof a < typeof b ? -1: 1;
});

