let products = [
    {
        id: 1,
        name: "Camiseta Básica",
        price: 49.90,
        category: "masculina",
        description: "Camiseta básica de algodão, disponível em várias cores."
    },
    {
        id: 2,
        name: "Vestido Floral",
        price: 129.90,
        category: "feminina",
        description: "Vestido floral leve e confortável para o verão."
    },
    {
        id: 3,
        name: "Calça Jeans",
        price: 89.90,
        category: "masculina",
        description: "Calça jeans moderna com corte slim."
    }
];

const productsGrid = document.getElementById('productsGrid');
const productForm = document.getElementById('productForm');
const formTitle = document.getElementById('formTitle');
const productId = document.getElementById('productId');
const productName = document.getElementById('productName');
const productPrice = document.getElementById('productPrice');
const productCategory = document.getElementById('productCategory');
const productDescription = document.getElementById('productDescription');
const saveProductBtn = document.getElementById('saveProductBtn');
const cancelEditBtn = document.getElementById('cancelEditBtn');
const confirmationModal = document.getElementById('confirmationModal');
const confirmationTitle = document.getElementById('confirmationTitle');
const confirmationMessage = document.getElementById('confirmationMessage');
const confirmActionBtn = document.getElementById('confirmActionBtn');
const cancelActionBtn = document.getElementById('cancelActionBtn');
const contactForm = document.getElementById('contactForm');

let currentProductId = null;
let productToDelete = null;

function renderProducts() {
    productsGrid.innerHTML = '';

    products.forEach(product => {
        const productCard = document.createElement('div');
        productCard.className = 'product-card';

        productCard.innerHTML = `
            <div class="product-image">
                <img src="data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMjAwIiBoZWlnaHQ9IjIwMCIgeG1lbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48cmVjdCB3aWR0aD0iMTAwJSI gaGVpZ2h0PSIxMDAlIiBmaWxsPSIjZTJlYmYzIi8+PHRleHQgeD0iNTAlIiB5PSI1MCUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxNiIgZmlsbD0iIzU1NSIgdGV4dC1hbmNob3I9Im1pZGRsZSIgZHk9Ii4zZW0iPkltYWdlbSBkbyBQcm9kdXRvPC90ZXh0Pjwvc3ZnPg==" alt="${product.name}">
            </div>
            <div class="product-info">
                <h3>${product.name}</h3>
                <p>${product.description}</p>
                <div class="product-price">R$ ${product.price.toFixed(2)}</div>
                <div class="product-actions">
                    <button class="btn-edit" data-id="${product.id}">Editar</button>
                    <button class="btn-delete" data-id="${product.id}">Excluir</button>
                </div>
            </div>
        `;

        productsGrid.appendChild(productCard);
    });

    document.querySelectorAll('.btn-edit').forEach(button => {
        button.addEventListener('click', (e) => {
            const id = parseInt(e.target.getAttribute('data-id'));
            editProduct(id);
        });
    });

    document.querySelectorAll('.btn-delete').forEach(button => {
        button.addEventListener('click', (e) => {
            const id = parseInt(e.target.getAttribute('data-id'));
            showDeleteConfirmation(id);
        });
    });
}

function editProduct(id) {
    const product = products.find(p => p.id === id);

    if (product) {
        formTitle.textContent = 'Editar Produto';
        productId.value = product.id;
        productName.value = product.name;
        productPrice.value = product.price;
        productCategory.value = product.category;
        productDescription.value = product.description;

        cancelEditBtn.style.display = 'inline-block';
        currentProductId = id;

        productForm.scrollIntoView({ behavior: 'smooth' });
    }
}

function cancelEdit() {
    formTitle.textContent = 'Adicionar Novo Produto';
    productForm.reset();
    productId.value = '';
    cancelEditBtn.style.display = 'none';
    currentProductId = null;
}

function saveProduct(e) {
    e.preventDefault();

    const productData = {
        name: productName.value,
        price: parseFloat(productPrice.value),
        category: productCategory.value,
        description: productDescription.value
    };

    if (currentProductId) {
        const index = products.findIndex(p => p.id === currentProductId);
        if (index !== -1) {
            products[index] = { ...products[index], ...productData };
        }
    } else {
        const newId = products.length > 0 ? Math.max(...products.map(p => p.id)) + 1 : 1;
        products.push({ id: newId, ...productData });
    }

    renderProducts();
    cancelEdit();

    alert('Produto salvo com sucesso!');
}

function showDeleteConfirmation(id) {
    const product = products.find(p => p.id === id);
    if (product) {
        productToDelete = id;
        confirmationTitle.textContent = 'Confirmar Exclusão';
        confirmationMessage.textContent = `Tem certeza que deseja excluir o produto "${product.name}"?`;
        confirmationModal.style.display = 'block';
    }
}

function deleteProduct() {
    if (productToDelete) {
        products = products.filter(p => p.id !== productToDelete);
        renderProducts();
        productToDelete = null;
        confirmationModal.style.display = 'none';

        alert('Produto excluído com sucesso!');
    }
}

function closeModals() {
    confirmationModal.style.display = 'none';
}

function submitContactForm(e) {
    e.preventDefault();

    const name = document.getElementById('contactName').value;
    const email = document.getElementById('contactEmail').value;
    const message = document.getElementById('contactMessage').value;

    console.log('Formulário de contato enviado:', { name, email, message });

    contactForm.reset();

    alert('Mensagem enviada com sucesso! Em breve entraremos em contato.');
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

document.addEventListener('DOMContentLoaded', () => {
    renderProducts();

    productForm.addEventListener('submit', saveProduct);
    cancelEditBtn.addEventListener('click', cancelEdit);

    confirmActionBtn.addEventListener('click', deleteProduct);
    cancelActionBtn.addEventListener('click', closeModals);

    contactForm.addEventListener('submit', submitContactForm);

    window.addEventListener('click', (e) => {
        if (e.target === confirmationModal) {
            confirmationModal.style.display = 'none';
        }
    });

    updateUserStatus();

function updateUserStatus() {
    const userActions = document.getElementById('userActions');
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
    updateUserStatus();
    });
});