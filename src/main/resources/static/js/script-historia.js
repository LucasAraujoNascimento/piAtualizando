function initHistoriaPage() {
    console.log('Página história inicializada');

    animateTimeline();

    updateUserStatus();
}

function animateTimeline() {
    const timelineItems = document.querySelectorAll('.timeline-item');

    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }
        });
    }, { threshold: 0.3 });

    timelineItems.forEach(item => {
        item.style.opacity = '0';
        item.style.transform = 'translateY(50px)';
        item.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
        observer.observe(item);
    });
}

function updateUserStatus() {
    const userActions = document.getElementById('userActions');
    if (!userActions) return;

    const user = JSON.parse(localStorage.getItem('user'));

    if (user) {
        userActions.innerHTML = `
            <span class="user-welcome">Olá, ${user.name}</span>
            <button id="logoutBtn">Sair</button>
        `;

        document.getElementById('logoutBtn').addEventListener('click', function() {
            localStorage.removeItem('user');
            updateUserStatus();
            window.location.reload();
        });
    } else {
        userActions.innerHTML = '<a href="login.html" class="btn-login">Login</a>';
    }
}

document.addEventListener('DOMContentLoaded', function() {
    initHistoriaPage();
});