let puntos = Number(localStorage.getItem("puntos")) || 0;
const elementosPuntos = document.getElementById("Puntos");

function confirmarSesion() {
  return localStorage.getItem("sesion") == "si";
}

function actualizarPuntos() {
  if (elementosPuntos) {
    elementosPuntos.textContent = puntos;
  }
}

function sumaPuntos() {
  if (confirmarSesion()) {
    puntos = puntos + 200;
    localStorage.setItem("puntos", puntos);
    actualizarPuntos();
  } else {
    alert("Hasi saioa apuntatzeko ekintzara");
  }
}

actualizarPuntos();

const btnInscripcion = document.getElementById("btn-inscripcion");
if (btnInscripcion) {
  btnInscripcion.addEventListener("click", sumaPuntos);
}