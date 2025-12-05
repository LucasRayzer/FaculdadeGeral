const IllegalArgumentError = function(msg){
    this.name = "IllegalArgumentError"
    this.message = msg;
}

function soma(a, b) {
    if (!a || !b) throw new IllegalArgumentError("Entrada Inválida!");
    return a + b;
 }
 
 try{
     soma(2);
 }catch(error){
     document.querySelector('#erro').textContent=error.message;
     
 }
 