package com.pdm0126.foodspot_00111522.data.repository

import com.pdm0126.foodspot_00111522.model.Dish
import com.pdm0126.foodspot_00111522.model.Restaurant

class DummyFoodRepository : FoodRepository {

    private val sampleRestaurants = listOf(
        // 1. Italiana / Pizzas
        Restaurant(
            id = 1,
            name = "Pizza Puch",
            description = "Las mejores pizzas artesanales de la ciudad",
            imageUrl = "https://images.unsplash.com/photo-1611915365928-565c527a0590?q=80&w=1025",
            categories = listOf("Italiana", "Pizzas"),
            menu = listOf(
                Dish(1, "Pizza Margarita", "Mozzarella, albahaca y tomate fresco", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=781"),
                Dish(2, "Pizza Pepperoni", "Pepperoni con queso mozzarella derretido", "https://unsplash.com/es/fotos/pizza-clasica-de-pepperoni-con-rebanadas-cortadas-aisladas-sobre-un-fondo-blanco-5B476qR_PzY"),
                Dish(3, "Pizza Hawaiana", "Jamón, piña, mozzarella y salsa de tomate", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=781")
            )
        ),
        // 2. Comida Rápida / Pollo
        Restaurant(
            id = 2,
            name = "Pollos Hermanos",
            description = "El mejor pollo frito y crujiente, ideal para compartir.",
            imageUrl = "https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?q=80&w=1170",
            categories = listOf("Comida Rápida", "Pollo"),
            menu = listOf(
                Dish(4, "Menú Campero Crujiente", "3 piezas de pollo con papas y pan", "https://images.unsplash.com/photo-1626082927389-6cd097cdc6ec?q=80&w=1170"),
                Dish(5, "Alitas Picantes", "Orden de 8 alitas bañadas en salsa buffalo", "https://images.unsplash.com/photo-1569691899455-88464f6d3ab1?q=80&w=987"),
                Dish(6, "Sándwich de Pollo", "Pechuga empanizada con mayonesa y pepinillos", "https://images.unsplash.com/photo-1606755962773-d324e0a13086?q=80&w=987")
            )
        ),
        // 3. Comida Rápida / Hamburguesas
        Restaurant(
            id = 3,
            name = "Burger Queen",
            description = "Hamburguesas clásicas con carne 100% de res a la parrilla.",
            imageUrl = "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=1065",
            categories = listOf("Comida Rápida", "Hamburguesas"),
            menu = listOf(
                Dish(7, "Doble Queso Burger", "Doble carne, doble queso cheddar y tocino", "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=999"),
                Dish(8, "Hamburguesa Clásica", "Carne, lechuga, tomate y cebolla", "https://images.unsplash.com/photo-1550547660-d9450f859349?q=80&w=1065"),
                Dish(9, "Aros de Cebolla", "Crujientes aros de cebolla empanizados", "https://images.unsplash.com/photo-1639024471283-03518883512d?q=80&w=1064")
            )
        ),
        // 4. Comida Rápida / Sándwiches
        Restaurant(
            id = 4,
            name = "Subwey",
            description = "Sándwiches preparados al instante con ingredientes frescos.",
            imageUrl = "https://unsplash.com/es/fotos/un-sandwich-grande-con-carne-lechuga-y-tomates-CEHrkWLPt8o",
            categories = listOf("Comida Rápida", "Sándwiches"),
            menu = listOf(
                Dish(10, "Sub de Pavo", "Pavo ahumado, queso suizo y vegetales frescos", "https://unsplash.com/es/fotos/sandwich-al-horno-VYfc_iLqe7U"),
                Dish(11, "Sándwich de Atún", "Ensalada de atún con mayonesa y apio", "https://images.unsplash.com/photo-1528735602780-2552fd46c7af?q=80&w=1173"),
                Dish(12, "Italiano Picante", "Salami, pepperoni, jamón y chiles", "https://unsplash.com/es/fotos/bocadillo-de-jamon-sobre-superficie-blanca-Gg5-K-mJwuQ")
            )
        ),
        // 5. Asiática / Sushi
        Restaurant(
            id = 5,
            name = "Sushi n Ramen 2go",
            description = "El mejor sushi y comida tradicional japonesa.",
            imageUrl = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?q=80&w=1170",
            categories = listOf("Asiática", "Sushi"),
            menu = listOf(
                Dish(13, "California Roll", "Cangrejo, aguacate y pepino", "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?q=80&w=1170"),
                Dish(14, "Spicy Tuna Roll", "Atún picante con salsa mayo-sriracha", "https://images.unsplash.com/photo-1553621042-f6e147245754?q=80&w=1025"),
                Dish(15, "Gyozas", "Empanadillas japonesas rellenas de cerdo", "https://images.unsplash.com/photo-1496116218417-1a781b1c416c?q=80&w=1170")
            )
        ),
        // 6. Asiática / Wok
        Restaurant(
            id = 6,
            name = "Wok Express",
            description = "Fideos y arroces salteados al wok con sabores intensos.",
            imageUrl = "https://images.unsplash.com/photo-1604908176997-125f25cc6f3d?q=80&w=1013",
            categories = listOf("Asiática"),
            menu = listOf(
                Dish(16, "Arroz Frito Especial", "Arroz salteado con pollo, res y camarón", "https://images.unsplash.com/photo-1604908176997-125f25cc6f3d?q=80&w=1013"),
                Dish(17, "Chow Mein de Pollo", "Fideos salteados con pollo y vegetales", "https://images.unsplash.com/photo-1585032226651-759b368d7246?q=80&w=992"),
                Dish(18, "Pollo Agridulce", "Trozos de pollo frito con salsa agridulce", "https://images.unsplash.com/photo-1525755662778-989d0524087e?q=80&w=987")
            )
        ),
        // 7. Italiana / Pastas
        Restaurant(
            id = 7,
            name = "Bambinos",
            description = "Pasta fresca preparada a mano todos los días.",
            imageUrl = "https://images.unsplash.com/photo-1473093295043-cdd812d0e601?q=80&w=1170",
            categories = listOf("Italiana"),
            menu = listOf(
                Dish(19, "Spaghetti Bolognese", "Pasta con salsa de carne tradicional", "https://images.unsplash.com/photo-1622973536968-3ead9e780960?q=80&w=1170"),
                Dish(20, "Fettuccine Alfredo", "Pasta en crema de queso parmesano", "https://images.unsplash.com/photo-1645112411341-6c4fd023714a?q=80&w=1170"),
                Dish(21, "Lasaña Clásica", "Capas de pasta, carne, queso y salsa roja", "https://images.unsplash.com/photo-1574894709920-11b28e7367e3?q=80&w=1035")
            )
        ),
        // 8. Cafetería / Hardware Themed
        Restaurant(
            id = 8,
            name = "Overclock Coffee",
            description = "El café perfecto para rendir al máximo nivel.",
            imageUrl = "https://images.unsplash.com/photo-1497935586351-b67a49e012bf?q=80&w=1171",
            categories = listOf("Cafetería", "Bebidas"),
            menu = listOf(
                Dish(22, "Espresso Doble", "Shot concentrado para despertar", "https://images.unsplash.com/photo-1510591509098-f4fdc6d0ff04?q=80&w=1170"),
                Dish(23, "Latte Frío", "Café con leche y hielo", "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?q=80&w=1169"),
                Dish(24, "Mamma's bread", "Pan de masa madre", "https://images.unsplash.com/photo-1509440159596-0249088772ff?q=80&w=1172")
            )
        ),
        // 9. Postres
        Restaurant(
            id = 9,
            name = "Sweet Treats",
            description = "Tartas, pasteles y delicias dulces para consentirte.",
            imageUrl = "https://images.unsplash.com/photo-1551024601-bec78aea704b?q=80&w=1064",
            categories = listOf("Postres"),
            menu = listOf(
                Dish(25, "Pastel de Chocolate", "Bizcocho húmedo de chocolate con trufa", "https://images.unsplash.com/photo-1578985545062-69928b1d9587?q=80&w=1089"),
                Dish(26, "Cheesecake de Fresa", "Tarta de queso con mermelada de fresa", "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?q=80&w=1170"),
                Dish(27, "Brownie con Helado", "Brownie caliente con helado de vainilla", "https://images.unsplash.com/photo-1564355808539-22fda35bed7e?q=80&w=1140")
            )
        ),
        // 10. Saludable
        Restaurant(
            id = 10,
            name = "Continue Green",
            description = "Opciones frescas, ligeras y llenas de energía.",
            imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?q=80&w=1170",
            categories = listOf("Saludable"),
            menu = listOf(
                Dish(28, "Ensalada César", "Lechuga, crutones, parmesano y aderezo", "https://images.unsplash.com/photo-1550304943-4f24f54ddde9?q=80&w=1170"),
                Dish(29, "Bowl de Quinoa", "Quinoa, aguacate, tomate y pollo a la plancha", "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?q=80&w=880"),
                Dish(30, "Jugo Verde", "Espinaca, apio, manzana y limón", "https://unsplash.com/es/fotos/un-batido-verde-en-un-frasco-de-vidrio-con-una-pajita-SE1aExJbszo")
            )
        )
    )

    override fun getAllRestaurants(): List<Restaurant> {
        return sampleRestaurants
    }

    override fun getRestaurantById(id: Int): Restaurant? {
        return sampleRestaurants.find { it.id == id }
    }

    override fun searchRestaurants(query: String): List<Restaurant> {
        if (query.isBlank()) return emptyList()
        val lowerQuery = query.lowercase()
        return sampleRestaurants.filter { restaurant ->
            restaurant.name.lowercase().contains(lowerQuery) ||
                    restaurant.menu.any { dish -> dish.name.lowercase().contains(lowerQuery) }
        }
    }
}