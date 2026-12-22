const API = 'http://localhost:8080/api';
const token = sessionStorage.getItem('token');

if (!token) {
  location.href = 'login.html';
}

document.querySelector('#btn-logout').addEventListener('click', () => {
  sessionStorage.removeItem('token');
  sessionStorage.removeItem('usuario');
  location.href = 'login.html';
});

async function cargarEquipos() {
  const res = await fetch(`${API}/equipos`, {
    headers: { Authorization: `Bearer ${token}` }
  });

  if (res.status === 401) {
    sessionStorage.removeItem('token');
    location.href = 'login.html';
    return;
  }

  const equipos = await res.json();
  document.querySelector('#lista').innerHTML = equipos.map((e) => `
    <div class="col-md-4">
      <div class="card shadow-sm h-100">
        <div class="card-body">
          <h5 class="card-title">${e.nombre}</h5>
          <p class="card-text">Puntos: ${e.puntos ?? 0}</p>
          <span class="badge bg-success">${e.estado ?? 'Activo'}</span>
        </div>
      </div>
    </div>
  `).join('');
}

cargarEquipos();