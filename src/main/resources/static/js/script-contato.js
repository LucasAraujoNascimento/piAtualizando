function initContatoPage() {
    console.log('Página de contato inicializada');

    initContactForm();

    initFAQ();

    updateUserStatus();
}

function initContactForm() {
    const contactForm = document.getElementById('contactForm');

    if (contactForm) {
        contactForm.addEventListener('submit', function(e) {
            e.preventDefault();

            if (validateContactForm()) {
                const formData = {
                    name: document.getElementById('name').value,
                    email: document.getElementById('email').value,
                    phone: document.getElementById('phone').value,
                    subject: document.getElementById('subject').value,
                    message: document.getElementById('message').value,
                    date: new Date().toISOString()
                };

                submitContactForm(formData);
            }
        });
    }
}

function validateContactForm() {
    const name = document.getElementById('name');
    const email = document.getElementById('email');
    const subject = document.getElementById('subject');
    const message = document.getElementById('message');

    let isValid = true;

    clearValidationErrors();

    if (!name.value.trim()) {
        showValidationError(name, 'Por favor, informe seu nome');
        isValid = false;
    }

    if (!email.value.trim()) {
        showValidationError(email, 'Por favor, informe seu email');
        isValid = false;
    } else if (!isValidEmail(email.value)) {
        showValidationError(email, 'Por favor, informe um email válido');
        isValid = false;
    }

    if (!subject.value) {
        showValidationError(subject, 'Por favor, selecione um assunto');
        isValid = false;
    }

    if (!message.value.trim()) {
        showValidationError(message, 'Por favor, escreva sua mensagem');
        isValid = false;
    }

    return isValid;
}

function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

function showValidationError(input, message) {
    const formGroup = input.closest('.form-group');

    const existingError = formGroup.querySelector('.error-message');
    if (existingError) {
        existingError.remove();
    }

    input.style.borderColor = '#dc3545';

    const errorElement = document.createElement('div');
    errorElement.className = 'error-message';
    errorElement.style.color = '#dc3545';
    errorElement.style.fontSize = '0.9rem';
    errorElement.style.marginTop = '5px';
    errorElement.textContent = message;

    formGroup.appendChild(errorElement);
}

function clearValidationErrors() {
    const errorMessages = document.querySelectorAll('.error-message');
    errorMessages.forEach(msg => msg.remove());

    const inputs = document.querySelectorAll('input, select, textarea');
    inputs.forEach(input => {
        input.style.borderColor = '#ddd';
    });
}

function submitContactForm(formData) {
    console.log('Formulário enviado:', formData);

    showNotification('Mensagem enviada com sucesso! Entraremos em contato em breve.', 'success');

    document.getElementById('contactForm').reset();


}

function showNotification(message, type) {
    const notification = document.createElement('div');
    notification.className = `notification ${type}`;
    notification.style.position = 'fixed';
    notification.style.top = '20px';
    notification.style.right = '20px';
    notification.style.padding = '15px 20px';
    notification.style.borderRadius = '4px';
    notification.style.color = 'white';
    notification.style.zIndex = '1000';
    notification.style.boxShadow = '0 3px 10px rgba(0, 0, 0, 0.2)';
    notification.style.opacity = '0';
    notification.style.transform = 'translateX(100%)';
    notification.style.transition = 'all 0.3s ease';

    if (type === 'success') {
        notification.style.backgroundColor = '#28a745';
    } else {
        notification.style.backgroundColor = '#dc3545';
    }

    notification.textContent = message;

    document.body.appendChild(notification);

    setTimeout(() => {
        notification.style.opacity = '1';
        notification.style.transform = 'translateX(0)';
    }, 100);

    setTimeout(() => {
        notification.style.opacity = '0';
        notification.style.transform = 'translateX(100%)';

        setTimeout(() => {
            if (notification.parentNode) {
                notification.parentNode.removeChild(notification);
            }
        }, 300);
    }, 5000);
}

function initFAQ() {
    const faqQuestions = document.querySelectorAll('.faq-question');

    faqQuestions.forEach(question => {
        question.addEventListener('click', function() {
            const faqItem = this.parentElement;
            faqItem.classList.toggle('active');
        });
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
    initContatoPage();
});