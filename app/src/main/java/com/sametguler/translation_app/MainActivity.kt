package com.sametguler.translation_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.core.view.WindowCompat
import com.sametguler.translation_app.model.LanguageItem
import com.sametguler.translation_app.ui.theme.Translation_appTheme
import com.sametguler.translation_app.viewmodel.TranslateViewModel
import kotlinx.coroutines.delay
import kotlin.text.ifEmpty

class MainActivity : ComponentActivity() {
    private val viewModel: TranslateViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_MyApp)

        // Sistem-level ActionBar’ı devre dışı bırak
        WindowCompat.setDecorFitsSystemWindows(window, false)

        super.onCreate(savedInstanceState)

        setContent {
            TranslatePage(viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TranslatePage(viewModel: TranslateViewModel) {
    LaunchedEffect(Unit) {
        viewModel.getLanguage()
        delay(100)
    }
    val translatedText = viewModel.result.collectAsState()
    val languageList = viewModel.languageList.collectAsState()
    val text = remember { mutableStateOf("") }
    val source = remember { mutableStateOf("en") }
    val sourceText = remember { mutableStateOf("English") }
    val targetText = remember { mutableStateOf("Turkish") }
    val target = remember { mutableStateOf("tr") }
    var sourceExpanded = remember { mutableStateOf(false) }
    var targetExpanded = remember { mutableStateOf(false) }

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.bgColor)
                ), title = { Text("IntelliVerse Translate", color = Color.White) })
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .background(color = colorResource(R.color.bgColorLight))
        ) {
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(color = Color.White)
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 25.dp, vertical = 10.dp)
                        .height(80.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(7.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Source", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            DropDownMenuLangComponent(
                                languageList = languageList.value,
                                selected = source,
                                selectedText = sourceText,
                                expanded = sourceExpanded,
                                label = "Source"
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = {
                            text.value = ""
                            viewModel.clearResult()
                            val fix = source.value
                            val fix2 = sourceText.value
                            source.value = target.value
                            sourceText.value = targetText.value
                            targetText.value = fix2
                            target.value = fix
                            println("Source => ${source.value} --- Target => ${target.value}")
                        }) {
                            Icon(
                                modifier = Modifier.size(25.dp),
                                painter = painterResource(R.drawable.refresh),
                                tint = Color.Black,
                                contentDescription = "change"
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Target", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            DropDownMenuLangComponent(
                                languageList = languageList.value,
                                selected = target,
                                selectedText = targetText,
                                expanded = targetExpanded,
                                label = "Target"
                            )
                        }
                    }

                }
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    label = { Text("Enter text", color = Color.White, fontSize = 18.sp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    //singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    ),
                    value = text.value,
                    onValueChange = {
                        text.value = it
                    },
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                    ),
                    shape = RoundedCornerShape(5.dp),
                    onClick = {
                        //translate
                        viewModel.translate(
                            text = text.value,
                            source = source.value,
                            target = target.value
                        )
                    }) {
                    Text("Translate", color = colorResource(R.color.bgColor))
                }
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    enabled = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    //singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        disabledTextColor = Color.Black
                    ),
                    value = translatedText.value,
                    onValueChange = {

                    },
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                    ),
                    shape = RoundedCornerShape(5.dp),
                    onClick = {
                        //clear
                        text.value = ""
                        viewModel.clearResult()
                    }) {
                    Text("Clear", color = colorResource(R.color.bgColor))
                }
            }
        }
    }
}

@Composable
fun DropDownMenuLangComponent(
    languageList: List<LanguageItem>,
    selected: MutableState<String>,
    selectedText: MutableState<String>,
    expanded: MutableState<Boolean>,
    label: String
) {
    val searchQuery = remember { mutableStateOf("") }

    Column {
        Button(
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.bgColor),
                contentColor = Color.White
            ),
            onClick = { expanded.value = !expanded.value }
        ) {
            Text(selectedText.value.ifEmpty { "Select language" }, fontSize = 18.sp)
        }

        if (expanded.value) {
            Popup(
                properties = PopupProperties(focusable = true),
                alignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .background(Color.White, shape = RoundedCornerShape(5.dp))
                        .border(1.dp, Color.Gray, RoundedCornerShape(5.dp))
                        .padding(8.dp)
                        .fillMaxWidth(0.6f)
                        .heightIn(max = 300.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery.value,
                        onValueChange = { searchQuery.value = it },
                        label = { Text("Search $label") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val filteredList = languageList.filter {
                        it.name.contains(searchQuery.value, ignoreCase = true)
                    }
                    LazyColumn {
                        items(filteredList.size) { index ->
                            val item = filteredList[index]
                            Text(
                                text = item.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        selected.value = item.language
                                        selectedText.value = item.name
                                        expanded.value = false
                                        searchQuery.value = ""
                                    }
                                    .padding(8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DropDownMenuLangSourceComponent(
    languageList: List<LanguageItem>,
    source: MutableState<String>,
    sourceText: MutableState<String>,
    sourceExpanded: MutableState<Boolean>
) {
    val searchQuery = remember { mutableStateOf("") }

    Column {
        Button(
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.bgColor),
                contentColor = Color.White
            ), onClick = {
                sourceExpanded.value = !sourceExpanded.value
            }) {
            Text(sourceText.value.ifEmpty { "Select language" }, fontSize = 20.sp)
        }

        if (sourceExpanded.value) {
            Column(
                modifier = Modifier
                    .background(color = Color.White)
                    .fillMaxWidth()
                    .padding(7.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery.value,
                    onValueChange = {
                        searchQuery.value = it
                    },
                    label = { Text("Source") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(7.dp))
                val filteredList = languageList.filter {
                    it.name.contains(searchQuery.value, ignoreCase = true)
                }
                LazyColumn {
                    items(filteredList.size) { index ->
                        val item = filteredList[index]

                        Text(
                            text = item.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    source.value = item.language // örn: "en", "tr"
                                    sourceText.value = item.name
                                    sourceExpanded.value = false
                                }
                                .padding(8.dp)
                        )

                    }
                }
            }
        }
    }

}

@Composable
fun DropDownMenuLangTargetComponent(
    languageList: List<LanguageItem>,
    target: MutableState<String>,
    targetText: MutableState<String>,
    targetExpanded: MutableState<Boolean>
) {
    val searchQuery = remember { mutableStateOf("") }
    Column {
        Button(
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.bgColor),
                contentColor = Color.White
            ), onClick = {
                targetExpanded.value = !targetExpanded.value
            }) {
            Text(targetText.value.ifEmpty { "Select language" }, fontSize = 20.sp)
        }

        if (targetExpanded.value) {
            Column(
                modifier = Modifier
                    .background(color = Color.White)
                    .fillMaxWidth()
                    .padding(7.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery.value,
                    onValueChange = {
                        searchQuery.value = it
                    },
                    label = { Text("Source") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(7.dp))
                val filteredList = languageList.filter {
                    it.name.contains(searchQuery.value, ignoreCase = true)
                }
                LazyColumn {
                    items(filteredList.size) { index ->
                        val item = filteredList[index]

                        Text(
                            text = item.name,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    target.value = item.language // örn: "en", "tr"
                                    targetText.value = item.name
                                    targetExpanded.value = false
                                }
                                .padding(8.dp)
                        )

                    }
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}