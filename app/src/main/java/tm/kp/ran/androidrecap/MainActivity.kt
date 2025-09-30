package tm.kp.ran.androidrecap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.rememberDrawerState
import kotlinx.coroutines.launch
import tm.kp.ran.androidrecap.ui.theme.AndroidRecapTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Kowshik yengu irunhtalum class ku varavum

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidRecapTheme {
            Column(Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {

                UiScreen()
                IamProfile()
                SettingsScreen()

                
                additionexplained("10", "20")

            }

            }
        }
    }


    @Composable
    fun UiScreen() {

        Column(Modifier.background(Color.Yellow)) {
            Text("I am ui screen", fontSize = 32.sp)
        }

    }

    @Composable
    fun IamProfile() {
        Column(Modifier.background(Color.Magenta)) {
            Text("I am profile screen")
        }
    }

    @Composable
    fun SettingsScreen() {

        var onoff by remember { mutableStateOf(false) }
        Column(Modifier.background(Color.Cyan)) {
            // settings screen uiux below code
            Text("Turn on dark mode")
            Switch(onoff, onCheckedChange = {
                onoff = it
            })


        }
    }


    @Composable
    fun additionexplained(a: String, b: String): String {

        var c by remember { mutableStateOf("") }

        Column {

            Button(onClick = {
                c = (a.toInt() + b.toInt()).toString()
            }) {
                Text("Add")
            }

            Text("additionexplained fn Addition is $c")

        }
        return c
    }

}