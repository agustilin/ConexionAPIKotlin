package com.example.pasteleriamilsabores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pasteleriamilsabores.navigation.NavGraph
import com.example.pasteleriamilsabores.navigation.Screen
import com.example.pasteleriamilsabores.ui.components.NavBar
import com.example.pasteleriamilsabores.ui.theme.PasteleriaTheme
import com.example.pasteleriamilsabores.ui.theme.Pink40
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() // Para que la UI ocupe toda la pantalla

        setContent {
            PasteleriaTheme {
                                val navController = rememberNavController()
                // SnackbarHostState is set up for future use to display snackbars from anywhere in the app.
                val snackbarHostState = remember { SnackbarHostState() }
                val navBackStackEntry = navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry.value?.destination?.route

                // Estado del Drawer
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val coroutineScope = rememberCoroutineScope()

                // Drawer principal
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    scrimColor = Pink40,
                    drawerContent = {
                        ModalDrawerSheet {
                            Text(
                                text = "Mil Sabores",
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier.padding(16.dp)
                            )
                            androidx.compose.material3.HorizontalDivider()

                            DrawerItem("Inicio", Screen.Home.route, currentRoute, navController, coroutineScope, drawerState)
                            DrawerItem("Nosotros", Screen.About.route, currentRoute, navController, coroutineScope, drawerState)
                            DrawerItem("Carrito", Screen.Cart.route, currentRoute, navController, coroutineScope, drawerState)
                            DrawerItem("Productos API", Screen.ApiProducts.route, currentRoute, navController, coroutineScope, drawerState)
                        }
                    }
                ) {
                    Scaffold(
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        topBar = {
                            if (currentRoute == Screen.Home.route || currentRoute == Screen.About.route) {
                                NavBar(
                                    navController = navController,
                                    currentRoute = currentRoute,
                                    onMenuClick = {
                                        coroutineScope.launch { drawerState.open() }
                                    }
                                )
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.background)
                                .padding(innerPadding)
                        ) {
                            NavGraph(
                                appContext = this@MainActivity,
                                navController = navController,
                                paddingValues = PaddingValues(0.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DrawerItem(
    text: String,
    route: String,
    currentRoute: String?,
    navController: NavHostController,
    coroutineScope: CoroutineScope,
    drawerState: DrawerState
) {
    val isSelected = currentRoute == route

    NavigationDrawerItem(
        label = { Text(text) },
        selected = isSelected,
        onClick = {
            coroutineScope.launch {
                drawerState.close()
                if (currentRoute != route) {
                    navController.navigate(route) {
                        launchSingleTop = true
                        popUpTo(Screen.Home.route)
                    }
                }
            }
        },
        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
    )
}
