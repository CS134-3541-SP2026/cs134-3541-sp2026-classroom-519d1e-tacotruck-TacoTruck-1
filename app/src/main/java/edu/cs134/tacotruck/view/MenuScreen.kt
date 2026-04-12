package edu.cs134.tacotruck.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.cs134.tacotruck.model.MenuItem
import edu.cs134.tacotruck.model.MenuItemData
import edu.cs134.tacotruck.viewmodel.TacoTruckViewModel

// NOTE: WHAT to display and HOW to display items should be separated
@Composable
fun MenuScreen(
    viewModel: TacoTruckViewModel,
    modifier: Modifier
) {
    // NEW: Get menu from single source of truth - SSOT
    val menuItems = MenuItemData.getMenuItems()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("🌮 Taco Truck Menu", style = MaterialTheme.typography.headlineMedium)

        menuItems.forEach { item ->
            Button(
                onClick = { viewModel.addItem(item) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("${item.name}...   $${String.format("%.2f", item.price)}")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}


// OLD CODE
//    // Taco Truck menu items
//    val taco = MenuItem("🌮 Taco", 3.0)
//    val burrito = MenuItem("🌯 Burrito", 7.0)
//    val guac = MenuItem("🥑 Guacamole", 2.5)
//    val horchata = MenuItem("🥛 Horchata", 2.0)
//    // NEW:
//    val carne_fries = MenuItem("🍟 Carne Asada Fries", 6.0)
//    val quesadilla = MenuItem("🌮 Quesadilla", 5.0)'
//
//    Column(
//        modifier = modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//
//        Text("🌮 Taco Truck Menu", style = MaterialTheme.typography.headlineMedium)
//
//        Button(onClick = { viewModel.addItem(taco) }) {
//            Text("Add Taco ($3)")
//        }
//
//        Button(onClick = { viewModel.addItem(burrito) }) {
//            Text("Add Burrito ($7)")
//        }
//
//        Button(onClick = { viewModel.addItem(guac) }) {
//            Text("Add Guacamole ($2.5)")
//        }
//
//        Button(onClick = { viewModel.addItem(horchata) }) {
//            Text("Add Horchata ($2)")
//        }
//
//        // NEW:
//        Button(onClick = { viewModel.addItem(carne_fries) }) {
//            Text("Add Carne Asada Fries ($6)")
//        }
//
//        Button(onClick = { viewModel.addItem(quesadilla) }) {
//            Text("Add Quesadilla ($5)")
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))