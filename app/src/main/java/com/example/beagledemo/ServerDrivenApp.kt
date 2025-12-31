package com.example.beagledemo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.JsonObject

@Composable
fun ServerDrivenApp() {
    var currentScreen by remember { mutableStateOf("home") }
    
    // Simulate server responses - in real app these would come from network calls
    val screenJson = when (currentScreen) {
        "home" -> LocalScreenData.homeScreen()
        "login" -> LocalScreenData.loginScreen()
        "success" -> LocalScreenData.successScreen()
        else -> LocalScreenData.homeScreen()
    }
    
    ComposeUIRenderer(
        screenJson = screenJson,
        onNavigate = { screen -> currentScreen = screen }
    )
}

@Composable
fun ComposeUIRenderer(
    screenJson: String,
    onNavigate: (String) -> Unit
) {
    val screenData = LocalScreenData.parseScreen(screenJson)
    val components = screenData.getAsJsonArray("children")
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        components.forEach { componentElement ->
            val component = componentElement.asJsonObject
            RenderComponent(component = component, onNavigate = onNavigate)
        }
    }
}

@Composable
fun RenderComponent(
    component: JsonObject,
    onNavigate: (String) -> Unit
) {
    val type = component.get("type").asString
    
    when (type) {
        "text" -> RenderText(component)
        "button" -> RenderButton(component, onNavigate)
        "input" -> RenderInput(component)
        "spacer" -> RenderSpacer()
    }
}

@Composable
fun RenderText(component: JsonObject) {
    val text = component.get("text")?.asString ?: ""
    val style = component.getAsJsonObject("style")
    
    // Parse style properties
    val fontSize = style?.get("fontSize")?.asFloat ?: 16f
    val color = style?.get("color")?.asString?.let { 
        Color(android.graphics.Color.parseColor(it)) 
    } ?: MaterialTheme.colorScheme.onSurface
    val textAlign = style?.get("textAlign")?.asString ?: "start"
    val marginBottom = style?.get("marginBottom")?.asInt ?: 0
    
    Text(
        text = text,
        fontSize = fontSize.sp,
        color = color,
        textAlign = when (textAlign) {
            "center" -> TextAlign.Center
            "end" -> TextAlign.End
            else -> TextAlign.Start
        },
        fontWeight = if (fontSize > 20) FontWeight.Bold else FontWeight.Normal,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = marginBottom.dp)
    )
}

@Composable
fun RenderButton(
    component: JsonObject,
    onNavigate: (String) -> Unit
) {
    val text = component.get("text")?.asString ?: "Button"
    val action = component.getAsJsonObject("action")
    val style = component.getAsJsonObject("style")
    val marginBottom = style?.get("marginBottom")?.asInt ?: 0
    
    Button(
        onClick = {
            action?.let { handleAction(it, onNavigate) }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = marginBottom.dp)
    ) {
        Text(text = text)
    }
}

@Composable
fun RenderInput(component: JsonObject) {
    val placeholder = component.get("placeholder")?.asString ?: ""
    val inputType = component.get("inputType")?.asString ?: "text"
    
    var value by remember { mutableStateOf("") }
    
    OutlinedTextField(
        value = value,
        onValueChange = { value = it },
        label = { Text(placeholder) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = when (inputType) {
            "email" -> KeyboardOptions(keyboardType = KeyboardType.Email)
            "password" -> KeyboardOptions(keyboardType = KeyboardType.Password)
            else -> KeyboardOptions.Default
        },
        visualTransformation = if (inputType == "password") {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        }
    )
}

@Composable
fun RenderSpacer() {
    Spacer(modifier = Modifier.height(16.dp))
}

private fun handleAction(action: JsonObject, onNavigate: (String) -> Unit) {
    val actionType = action.get("type")?.asString
    
    when (actionType) {
        "navigate" -> {
            val screen = action.get("screen")?.asString ?: "home"
            onNavigate(screen)
        }
        "showToast" -> {
            // In a real app, you'd show a toast or snackbar here
            println("Toast: ${action.get("message")?.asString}")
        }
    }
}