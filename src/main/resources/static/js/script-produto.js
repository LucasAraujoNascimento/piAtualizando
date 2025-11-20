const productsByCategory = {
    vestidos: [
        {
            id: 1,
            name: "Vestido Floral",
            price: 129.90,
            description: "Vestido floral leve e confortável para o verão.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        },
        {
            id: 2,
            name: "Vestido Longo Elegante",
            price: 189.90,
            description: "Vestido longo para ocasiões especiais.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        },
        {
            id: 3,
            name: "Vestido Curto Casual",
            price: 99.90,
            description: "Vestido curto para o dia a dia.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        }
    ],
    blusas: [
        {
            id: 6,
            name: "Blusa Básica",
            price: 49.90,
            description: "Blusa básica de algodão, disponível em várias cores.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        },
        {
            id: 7,
            name: "Blusa de Seda",
            price: 89.90,
            description: "Blusa elegante de seda natural.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        }
    ],
    calcas: [
        {
            id: 11,
            name: "Calça Jeans",
            price: 89.90,
            description: "Calça jeans moderna com corte slim.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        },
        {
            id: 12,
            name: "Calça Social",
            price: 119.90,
            description: "Calça social para ambiente corporativo.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        },
        {
            id: 13,
            name: "Calça Legging",
            price: 59.90,
            description: "Calça legging confortável para exercícios.",
            image: "data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMzAwIiBoZWlnaHQ9IjMwMCI+PHJlY3Qgd2lkdGg9IjEwMCUiIGhlaWdodD0iMTAwJSIgZmlsbD0iI2UyZWJmMyIvPjwvc3ZnPg=="
        }
    ]
};

function initProductsPage() {
    initCarousels();
    updateUserStatus();
}

document.addEventListener('DOMContentLoaded', function() {
    initProductsPage();
});
