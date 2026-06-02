package edu.cs134.tacotruck.model

import edu.cs134.tacotruck.model.MenuItem

data class MenuItem(
    val id: String,
    val name: String,
    val price: Double
)

object MenuItemData {
    fun getMenuItems(): List<MenuItem> = listOf (
        // Taco Truck menu items - NOTE: Moved from MenuScreen.kt
        MenuItem("taco","🌮 Taco", 3.00),
        MenuItem("burrito", "🌯 Burrito", 7.00),
        MenuItem("guac", "🥑 Guacamole", 2.50),
        MenuItem("horchata", "🥛 Horchata", 2.00),
        // NEW:
        MenuItem("carne_fries", "🍟 Carne Asada Fries", 6.0),
        MenuItem("quesadilla", "🌮 Quesadilla", 5.00)
    )

    fun getMenuItemID(id: String): MenuItem? =
        getMenuItems().find { it.id == id }
}
