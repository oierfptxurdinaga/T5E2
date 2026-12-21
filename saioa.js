function iniciarSesion(nombUsuario) {
  if (nombUsuario.trim() != "") {
    localStorage.setItem("sesion", "si");
  }
}

function cerrarSesion() {
  localStorage.removeItem("sesion");
}