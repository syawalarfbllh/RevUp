package com.example.revup.ui

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavHostController
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditMotorScreen(
    navController: NavHostController,
    viewModel: MotorViewModel,
    motorId: Int? // Null berarti mode Tambah, non-null berarti mode Edit
) {
    val motorToEdit = if (motorId != null) {
        viewModel.allMotors.collectAsState().value.find { it.id == motorId }
    } else {
        null
    }

    var currentStep by remember { mutableStateOf(1) }
    var name by remember { mutableStateOf(motorToEdit?.name ?: "") }
    var price by remember { mutableStateOf(motorToEdit?.price?.toString() ?: "") }
    var category by remember { mutableStateOf(motorToEdit?.category ?: "Matic") }
    var condition by remember { mutableStateOf(motorToEdit?.condition ?: "Baru") }
    var description by remember { mutableStateOf(motorToEdit?.description ?: "") }
    var address by remember { mutableStateOf(motorToEdit?.address ?: "B - Jakarta") }
    var hasBpkb by remember { mutableStateOf(motorToEdit?.hasBpkb ?: true) }
    var hasStnk by remember { mutableStateOf(motorToEdit?.hasStnk ?: true) }
    var imageUri by remember { mutableStateOf<Uri?>(motorToEdit?.imageUri?.let { Uri.parse(it) }) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (motorId == null) "Jual Motor (Langkah $currentStep/3)" else "Edit Motor") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        AnimatedContent(targetState = currentStep, label = "Wizard Steps") { step ->
            when (step) {
                1 -> Step1InfoDasar(paddingValues, name, { name = it }, price, { price = it }, description, { description = it }) { currentStep++ }
                2 -> Step2Spesifikasi(paddingValues, category, { category = it }, address, { address = it }, hasBpkb, { hasBpkb = it }, hasStnk, { hasStnk = it }) { currentStep++ }
                3 -> Step3Foto(paddingValues, imageUri, { imageUri = it }) {
                    if (motorToEdit == null) {
                        viewModel.saveMotor(name, price, category, condition, imageUri.toString(), description, address, hasBpkb, hasStnk)
                    } else {
                        val updatedMotor = motorToEdit.copy(name = name, price = price.toLongOrNull() ?: 0, category = category, condition = condition, imageUri = imageUri.toString(), description = description, address = address, hasBpkb = hasBpkb, hasStnk = hasStnk)
                        viewModel.updateMotor(updatedMotor)
                    }
                    navController.popBackStack()
                }
            }
        }
    }
}

// --- STEP 1 COMPOSABLE ---
@Composable
private fun Step1InfoDasar(
    padding: PaddingValues, name: String, onNameChange: (String) -> Unit,
    price: String, onPriceChange: (String) -> Unit,
    description: String, onDescriptionChange: (String) -> Unit, onNext: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(value = name, onValueChange = onNameChange, label = { Text("Judul Iklan") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = price, onValueChange = onPriceChange, label = { Text("Harga") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = description, onValueChange = onDescriptionChange, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth().height(150.dp))
        Spacer(Modifier.weight(1f))
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth(), enabled = name.isNotBlank() && price.isNotBlank()) { Text("Lanjut") }
    }
}

// --- STEP 2 COMPOSABLE ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Step2Spesifikasi(
    padding: PaddingValues, category: String, onCategoryChange: (String) -> Unit,
    address: String, onAddressChange: (String) -> Unit,
    hasBpkb: Boolean, onBpkbChange: (Boolean) -> Unit,
    hasStnk: Boolean, onStnkChange: (Boolean) -> Unit, onNext: () -> Unit
) {
    val categories = listOf("Matic", "Sport", "Bebek", "Custom", "Listrik")
    val addresses = listOf("B - Jakarta", "D - Bandung", "L - Surabaya", "A - Aceh", "E - Cirebon")
    var categoryExpanded by remember { mutableStateOf(false) }
    var addressExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ExposedDropdownMenuBox(expanded = categoryExpanded, onExpandedChange = { categoryExpanded = !categoryExpanded }) {
            OutlinedTextField(value = category, onValueChange = {}, readOnly = true, label = { Text("Kategori") }, modifier = Modifier.menuAnchor().fillMaxWidth(), trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(categoryExpanded) })
            ExposedDropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                categories.forEach { cat -> DropdownMenuItem(text = { Text(cat) }, onClick = { onCategoryChange(cat); categoryExpanded = false }) }
            }
        }
        ExposedDropdownMenuBox(expanded = addressExpanded, onExpandedChange = { addressExpanded = !addressExpanded }) {
            OutlinedTextField(value = address, onValueChange = {}, readOnly = true, label = { Text("Lokasi (Plat)") }, modifier = Modifier.menuAnchor().fillMaxWidth(), trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(addressExpanded) })
            ExposedDropdownMenu(expanded = addressExpanded, onDismissRequest = { addressExpanded = false }) {
                addresses.forEach { adr -> DropdownMenuItem(text = { Text(adr) }, onClick = { onAddressChange(adr); addressExpanded = false }) }
            }
        }
        Text("Kelengkapan Surat", fontWeight = FontWeight.Bold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = hasBpkb, onCheckedChange = onBpkbChange); Text("BPKB")
            Spacer(Modifier.width(16.dp)); Checkbox(checked = hasStnk, onCheckedChange = onStnkChange); Text("STNK")
        }
        Spacer(Modifier.weight(1f))
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text("Lanjut") }
    }
}

// --- STEP 3 COMPOSABLE ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Step3Foto(
    padding: PaddingValues, imageUri: Uri?, onImageUriChange: (Uri?) -> Unit, onFinish: () -> Unit
) {
    val context = LocalContext.current
    var showSheet by remember { mutableStateOf(false) }
    val tempUri = remember { FileProvider.getUriForFile(context, "com.example.revup.fileprovider", File(context.cacheDir, "temp_image.jpg")) }
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> onImageUriChange(uri); showSheet = false }
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success -> if (success) onImageUriChange(tempUri); showSheet = false }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { if (it) cameraLauncher.launch(tempUri) else Toast.makeText(context, "Izin kamera ditolak", Toast.LENGTH_SHORT).show() }

    Column(
        modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { showSheet = true }, modifier = Modifier.fillMaxWidth()) { Text(if (imageUri == null) "Pilih Foto Motor" else "Ganti Foto") }
        Spacer(Modifier.weight(1f))
        Button(onClick = onFinish, modifier = Modifier.fillMaxWidth(), enabled = imageUri != null) { Text("Selesai") }
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
            Row(Modifier.fillMaxWidth().padding(32.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = { val p = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA); if (p == PackageManager.PERMISSION_GRANTED) cameraLauncher.launch(tempUri) else permissionLauncher.launch(Manifest.permission.CAMERA) }) { Icon(Icons.Default.CameraAlt, null, modifier = Modifier.size(48.dp)) }; Text("Kamera")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = { galleryLauncher.launch("image/*") }) { Icon(Icons.Default.PhotoLibrary, null, modifier = Modifier.size(48.dp)) }; Text("Galeri")
                }
            }
        }
    }
}