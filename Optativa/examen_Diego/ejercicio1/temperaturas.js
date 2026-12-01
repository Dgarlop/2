function pedirTemperaturas(){
    let pedir = prompt("Temperatura").split(",");
    let lista = []
    lista.push(pedir);
    console.log(isNaN.pedir[1])
    let valido = []
    for(let i = 0; i< lista.lenght; i++){
        console.log(lista.length)
        if(isNaN.lista[i] || lista[i] <50 || lista[i] > -50){
            console.log("Temperatura no valida: " + lista[i])
        }else{
            console.log("añadiendo")
            valido.push(lista[i])
        }
    }
    return valido;
}

function calcularMedia(lista){
    let media = 0;
    for(let i = 0; i< lista.lenght; i++){      
        media + lista[i];
    }
    media / lista.lenght
    return media
}
 
function clasificar(temp){
    Math.floor(temp/10);
    switch (true){
        case temp < 10 :
            console.log("Frio");
        case temp >= 10 && temp <=19 : 
            console.log("Templado")
        case temp >= 20 && temp <=29 : 
            console.log("Calor");
        case temp > 30: 
            console.log("Mucho calor");
    } 
}
let validos = pedirTemperaturas();
clasificar(25);