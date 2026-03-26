//funciones tradicionales
function saludar(){
    console.log('Hola JavaScript');
}
function saludar2(nombre){
    console.log('Hola mundo', nombre )
}

function sumar (numero1, numero2){
    return numero1+numero2
}

saludar ();
saludar2 ('Luis');
let suma= suma(5,6);
console.log('La suma es:' + suma);


//funciones anonimas
const saludar3= function(){
    console.log('Hola desde anonima');

}
const saludar4 = function(){
    console.log('Hola:  ' + nombre);

}
const sumar2 = function(numero1, numero2){
    return numero1+numero2

}
saludar3();
saludar4('Roberta');
console.log(sumar(6,8));
//funciones de flecha (lambdas)

const saludar5 = () =>{
    console.log("Hola" + nombre);

}
const sumar3 =(n1,n2,) =>{
    return n1,n2
}
const sumar4 = (n1,n2)  => n1+n2;
