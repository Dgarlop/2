function cambiarDescripcion() {
    document.getElementById("descripcion").textContent = "Desde los años 70, los videouegos han marcado generaciones.";
}
function anadirCita() {
    var citas = document.getElementById("citas");
    var nuevaCita = document.createElement("li");
    nuevaCita.textContent = "La nostalgia tambien se juega y venir a clase es importante.";
    citas.appendChild(nuevaCita);
}   
function eliminarUltimaCita(){
    var citas = document.getElementById("citas");
    citas.removeChild(citas.lastChild);
}
function resaltarUltimaCita(){
    var citas = document.getElementById("citas");
    citas.lastChild.style.fontWeight = "bold";
}
function anadirCitaPersonalizada(){
    var citaperso = document.getElementById("nuevaCita");
    if (citaperso.value != "") {
        var citas = document.getElementById("citas");
        var nuevaCita = document.createElement("li");
        nuevaCita.textContent = citaperso.value;
        citas.appendChild(nuevaCita);
    }
}