const container = document.getElementById('container');
document.getElementById('register').addEventListener('click', () => container.classList.add("active"));
document.getElementById('login').addEventListener('click', () => container.classList.remove("active"));

// Cadastro
document.getElementById('form-register').addEventListener('submit', function (e) {
    e.preventDefault();

    const name = document.getElementById('register-name').value;
    const email = document.getElementById('register-email').value;
    const password = document.getElementById('register-password').value;

    const user = {
        name: name,
        email: email,
        password: password
    };

    fetch("http://localhost:8080/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    })
    .then(response => {
        if (response.ok) {
            console.log("Cadastro feito com sucesso! Faça login.");
        } else {
            console.log("Erro ao cadastrar. Verifique os dados.");
        }
    })
    .catch(error => {
        console.log("Error during registration:", error);
    });
});

// Login
document.getElementById('form-login').addEventListener('submit', function (e) {
    e.preventDefault();

    const email = document.getElementById('login-email').value;
    const password = document.getElementById('login-password').value;

    const credentials = {
        email: email,
        password: password
    };

    fetch("http://localhost:8080/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(credentials)
    })
    .then(response => {
        if (response.ok) {
            return response.text();
        } else {
            throw new Error("Email ou senha inválidos");
        }
    })
    .then(token => {
        localStorage.setItem('token', token);

        const payload = JSON.parse(atob(token.split('.')[1]));
        const role = payload.role;

        if (role === "ADMIN") {
            window.location.href = "/html/admin.html";
        } else {
            window.location.href = "/html/user.html";
        }
    })
    .catch(error => {
        console.log("Error during login:", error);
    });
});