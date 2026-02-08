package id.ac.itera.nim123140142.tugas1.composeapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource

import tugas1mobile.composeapp.generated.resources.Res
import tugas1mobile.composeapp.generated.resources.compose_multiplatform

@Composable
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }

        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "Tugas Praktikum 1",
                fontSize = 24.sp,
                modifier = Modifier.padding(top = 24.dp)
            )

            Text(
                text = "Nama: Keira Lakeisha Fachra Fuady",
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 12.dp)
            )

            Text(
                text = "NIM: 123140142",
                fontSize = 16.sp
            )
            // -----------------------

            Button(
                onClick = { showContent = !showContent },
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text("Cek Platform")
            }

            AnimatedVisibility(showContent) {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Halo Keira! Aplikasi berjalan lancar.")
                }
            }
        }
    }
}