document.addEventListener('DOMContentLoaded', function() {
    const loginForm = document.getElementById('loginForm');

    loginForm.addEventListener('submit', function(e) {
        e.preventDefault();

        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;


        const user = {
            name: 'Maria Silva',
            email: email
        };

        localStorage.setItem('user', JSON.stringify(user));

        window.location.href = 'index.html';
    });

    const user = JSON.parse(localStorage.getItem('user'));
    if (user) {
        window.location.href = 'index.html';
    }
});