const puntosGuardados = localStorage.getItem("puntos") || 0;
const elPuntos = document.getElementById("Puntos");

if (elPuntos) {
  elPuntos.textContent = puntosGuardados;
}