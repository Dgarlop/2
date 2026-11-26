function pedirNotas() {
    let notas = prompt("Ingrese las notas separadas por comas:").split(",");
    let notasvalidas = [];
    for (let i = 0; i < notas.length; i++) {0.
        if(isNaN(notas[i]) || notas[i] < 0 || notas[i] > 10) {
            console.log("Nota inválida:", notas[i]);

        } else {
            notasvalidas.push(notas[i]);
        }
    }
    return notasvalidas;
}

function calcularMedia(notasValidas) {
    let suma = 0;
    for (let i = 0; i < notasValidas.length; i++) {
        suma += parseFloat(notasValidas[i]);
    }
    let media = suma / notasValidas.length;
    return media;
}

function calificacion(media) {
    switch (true) {
        case media < 5:
            return "Insuficiente";
        case media >= 5 && media < 6:
            return "Suficiente";
        case media >= 6 && media < 7:
            return "Bien";
        case media >= 7 && media < 9:
            return "Notable";
        case media >= 9 && media <= 10:
            return "Sobresaliente";
    }
}
let notasValidas = pedirNotas();
let media = calcularMedia(notasValidas);
let calificacionFinal = calificacion(media);
alert("La media es: " + media + " - " + calificacionFinal + "\nAprobados: " + notasValidas.filter(nota => nota >= 5).length + " de " + notasValidas.length);