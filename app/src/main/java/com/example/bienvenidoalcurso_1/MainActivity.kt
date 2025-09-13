package com.example.bienvenidoalcurso_1
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExampleLazyColumn()
        }
    }
}


@Composable
fun ExampleLazyColumn() {
    LazyColumn {
        items(5) { index ->
            Text("Elemento $index", fontSize = 18.sp, modifier = Modifier.padding(8.dp))
        }
    }
}
@Preview @Composable fun PreviewLazyColumn() { ExampleLazyColumn() }

@Composable
fun ExampleLazyRow() {
    LazyRow {
        items(5) { index ->
            Text("Item $index", fontSize = 18.sp, modifier = Modifier.padding(8.dp))
        }
    }
}
@Preview @Composable fun PreviewLazyRow() { ExampleLazyRow() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Scaffold Example") }) },
        content = { padding ->
            Text("Contenido principal", modifier = Modifier.padding(padding).padding(16.dp))
        }
    )
}
@Preview @Composable fun PreviewScaffold() { ExampleScaffold() }

@Composable
fun ExampleSurface() {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        color = MaterialTheme.colorScheme.primary
    ) {
        Text("Surface con color primario", modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onPrimary)
    }
}
@Preview @Composable fun PreviewSurface() { ExampleSurface() }

@Composable
fun ExampleChip() {
    AssistChip(onClick = {}, label = { Text("Chip Example") })
}
@Preview @Composable fun PreviewChip() { ExampleChip() }

@Composable
fun ExampleFlowRow() {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        repeat(3) { Text("Item $it", modifier = Modifier.padding(8.dp)) }
    }
}
@Preview @Composable fun PreviewFlowRow() { ExampleFlowRow() }

@Composable
fun ExampleFlowColumn() {
    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        repeat(3) { Text("Elemento $it", modifier = Modifier.padding(8.dp)) }
    }
}
@Preview @Composable fun PreviewFlowColumn() { ExampleFlowColumn() }

@Composable
fun ExampleAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            confirmButton = {
                TextButton(onClick = { open = false }) { Text("OK") }
            },
            title = { Text("Alerta") },
            text = { Text("Este es un AlertDialog en Compose.") }
        )
    }
}
@Preview @Composable fun PreviewAlertDialog() { ExampleAlertDialog() }

@Composable
fun ExampleCard() {
    Card(modifier = Modifier.padding(16.dp)) {
        Text("Contenido en un Card", modifier = Modifier.padding(16.dp))
    }
}
@Preview @Composable fun PreviewCard() { ExampleCard() }

@Composable
fun ExampleCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text("Opción seleccionada: $checked")
    }
}
@Preview @Composable fun PreviewCheckbox() { ExampleCheckbox() }

@Composable
fun ExampleFloatingActionButton() {
    FloatingActionButton(onClick = {}) {
        Text("+")
    }
}
@Preview @Composable fun PreviewFAB() { ExampleFloatingActionButton() }

@Composable
fun ExampleProgressBar() {
    CircularProgressIndicator(modifier = Modifier.padding(16.dp))
}
@Preview @Composable fun PreviewProgressBar() { ExampleProgressBar() }

@Composable
fun ExampleRadioButton() {
    var selected by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(16.dp)) {
        RadioButton(selected = selected, onClick = { selected = !selected })
        Text("Seleccionado: $selected")
    }
}
@Preview @Composable fun PreviewRadioButton() { ExampleRadioButton() }

@Composable
fun ExampleSlider() {
    var value by remember { mutableStateOf(0f) }
    Column(modifier = Modifier.padding(16.dp)) {
        Slider(value = value, onValueChange = { value = it })
        Text("Valor: $value")
    }
}
@Preview @Composable fun PreviewSlider() { ExampleSlider() }

@Composable
fun ExampleSpacer() {
    Column {
        Text("Texto arriba")
        Spacer(modifier = Modifier.height(20.dp))
        Text("Texto abajo")
    }
}
@Preview @Composable fun PreviewSpacer() { ExampleSpacer() }

@Composable
fun ExampleSwitch() {
    var checked by remember { mutableStateOf(false) }
    Switch(checked = checked, onCheckedChange = { checked = it })
}
@Preview @Composable fun PreviewSwitch() { ExampleSwitch() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleTopAppBar() {
    TopAppBar(title = { Text("Top App Bar") })
}
@Preview @Composable fun PreviewTopAppBar() { ExampleTopAppBar() }

@Composable
fun ExampleDivider() {
    Column {
        Text("Arriba")
        Divider()
        Text("Abajo")
    }
}
@Preview @Composable fun PreviewDivider() { ExampleDivider() }

@Composable
fun ExampleOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Escribe algo") })
}
@Preview @Composable fun PreviewOutlinedTextField() { ExampleOutlinedTextField() }

@Composable
fun ExampleSnackbar() {
    Snackbar { Text("Este es un Snackbar") }
}
@Preview @Composable fun PreviewSnackbar() { ExampleSnackbar() }

@Composable
fun ExampleTabRow() {
    var selectedTab by remember { mutableStateOf(0) }
    TabRow(selectedTabIndex = selectedTab) {
        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) { Text("Tab 1") }
        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) { Text("Tab 2") }
    }
}
@Preview @Composable fun PreviewTabRow() { ExampleTabRow() }