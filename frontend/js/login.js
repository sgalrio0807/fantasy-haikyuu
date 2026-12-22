const API = 'http://localhost:8080/api';

document.querySelector('#form-login').addEventListener('submit', async (e) => {
  e.preventDefault();
  const errorBox = document.querySelector('#error');
  errorBox.classList.add('d-none');

  const datos = {
    email: e.target.email.value,
    password: e.target.password.value
  };

  try {
    const res = await fetch(`${API}/auth/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(datos)
    });
    const json = await res.json();

    if (!res.ok) {
      errorBox.textContent = json.error || 'Email o contraseña incorrectos';
      errorBox.classList.remove('d-none');
      return;
    }

    sessionStorage.setItem('token', json.token);
    sessionStorage.setItem('usuario', JSON.stringify(json.usuario));
    location.href = 'equipos.html';
  } catch (err) {
    errorBox.textContent = 'No se pudo conectar con el servidor';
    errorBox.classList.remove('d-none');
  }
});