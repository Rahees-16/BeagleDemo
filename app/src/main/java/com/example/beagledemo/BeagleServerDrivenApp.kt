package com.example.beagledemo

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.google.gson.JsonObject
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// Beagle-inspired Server-Driven UI App
@Composable
fun BeagleServerDrivenApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var screenData by remember { mutableStateOf<JsonObject?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    
    // Simulate Beagle screen fetching
    LaunchedEffect(currentScreen) {
        isLoading = true
        // Simulate network delay
        kotlinx.coroutines.delay(500)
        
        // For demo purposes, use local data
        // In real Beagle implementation, this would fetch from server
        val json = when (currentScreen) {
            "home" -> BeagleScreenData.homeScreen()
            "login" -> BeagleScreenData.loginScreen()
            "profile" -> BeagleScreenData.profileScreen()
            "success" -> BeagleScreenData.successScreen()
            else -> BeagleScreenData.homeScreen()
        }
        
        screenData = Gson().fromJson(json, JsonObject::class.java)
        isLoading = false
    }
    
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        screenData?.let { data ->
            BeagleRenderer(
                screenData = data,
                onAction = { action -> 
                    handleBeagleAction(action) { newScreen ->
                        currentScreen = newScreen
                    }
                }
            )
        }
    }
}

@Composable
fun BeagleRenderer(
    screenData: JsonObject,
    onAction: (JsonObject) -> Unit
) {
    val children = screenData.getAsJsonArray("children")
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        children?.forEach { element ->
            val component = element.asJsonObject
            BeagleComponent(
                component = component,
                onAction = onAction
            )
        }
    }
}

@Composable
fun BeagleComponent(
    component: JsonObject,
    onAction: (JsonObject) -> Unit
) {
    val componentType = component.get("_beagleType_")?.asString ?: component.get("type")?.asString
    
    when (componentType) {
        "beagle:text", "text" -> BeagleText(component)
        "beagle:button", "button" -> BeagleButton(component, onAction)
        "beagle:textInput", "input" -> BeagleTextInput(component)
        "beagle:container", "container" -> BeagleContainer(component, onAction)
        "beagle:spacer", "spacer" -> BeagleSpacer(component)
        "beagle:image", "image" -> BeagleImage(component)
    }
}

@Composable
fun BeagleText(component: JsonObject) {
    val text = component.get("text")?.asString ?: ""
    val style = component.getAsJsonObject("style")
    val textColor = component.get("textColor")?.asString
    
    val fontSize = style?.get("fontSize")?.asFloat ?: 16f
    val fontWeight = if (style?.get("fontWeight")?.asString == "BOLD") FontWeight.Bold else FontWeight.Normal
    val color = textColor?.let { Color(android.graphics.Color.parseColor(it)) } 
        ?: MaterialTheme.colorScheme.onSurface
    
    Text(
        text = text,
        fontSize = fontSize.sp,
        fontWeight = fontWeight,
        color = color,
        textAlign = when (style?.get("alignment")?.asString) {
            "CENTER" -> TextAlign.Center
            "RIGHT" -> TextAlign.End
            else -> TextAlign.Start
        },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BeagleButton(
    component: JsonObject,
    onAction: (JsonObject) -> Unit
) {
    val text = component.get("text")?.asString ?: "Button"
    val onPress = component.getAsJsonArray("onPress")
    val style = component.getAsJsonObject("style")
    val backgroundColor = component.get("backgroundColor")?.asString
    
    Button(
        onClick = {
            onPress?.forEach { actionElement ->
                onAction(actionElement.asJsonObject)
            }
        },
        colors = backgroundColor?.let { 
            ButtonDefaults.buttonColors(
                containerColor = Color(android.graphics.Color.parseColor(it))
            )
        } ?: ButtonDefaults.buttonColors(),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = text)
    }
}

@Composable
fun BeagleTextInput(component: JsonObject) {
    val placeholder = component.get("placeholder")?.asString ?: ""
    val inputType = component.get("type")?.asString ?: "TEXT"
    var value by remember { mutableStateOf("") }
    
    OutlinedTextField(
        value = value,
        onValueChange = { value = it },
        label = { Text(placeholder) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
}

@Composable
fun BeagleContainer(
    component: JsonObject,
    onAction: (JsonObject) -> Unit
) {
    val children = component.getAsJsonArray("children")
    val flex = component.getAsJsonObject("style")?.getAsJsonObject("flex")
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        children?.forEach { element ->
            BeagleComponent(
                component = element.asJsonObject,
                onAction = onAction
            )
        }
    }
}

@Composable
fun BeagleSpacer(component: JsonObject) {
    val size = component.get("size")?.asInt ?: 16
    Spacer(modifier = Modifier.height(size.dp))
}

@Composable
fun BeagleImage(component: JsonObject) {
    val path = component.get("path")?.asJsonObject
    val url = path?.get("url")?.asString
    
    // For demo purposes, just show placeholder
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "🖼️ Image: ${url ?: "placeholder"}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

private fun handleBeagleAction(action: JsonObject, onNavigate: (String) -> Unit) {
    val actionType = action.get("_beagleAction_")?.asString ?: action.get("type")?.asString
    
    when (actionType) {
        "beagle:pushView", "navigate" -> {
            val route = action.getAsJsonObject("route")
            val screen = route?.get("screen")?.asString 
                ?: action.get("screen")?.asString 
                ?: "home"
            onNavigate(screen)
        }
        "beagle:alert", "alert" -> {
            // In real app, show alert dialog
            println("Alert: ${action.get("message")?.asString}")
        }
        "beagle:sendRequest", "request" -> {
            // In real app, make HTTP request
            println("Request: ${action.get("url")?.asString}")
        }
    }
}

// Beagle-compatible screen data
object BeagleScreenData {
    fun homeScreen(): String = """
        {
            "_beagleType_": "beagle:container",
            "children": [
                {
                    "_beagleType_": "beagle:text",
                    "text": "🚀 Beagle Demo App",
                    "textColor": "#2196F3",
                    "style": {
                        "fontSize": 28,
                        "fontWeight": "BOLD",
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 24
                },
                {
                    "_beagleType_": "beagle:text",
                    "text": "Welcome to our Server-Driven UI demo using Beagle framework concepts!",
                    "style": {
                        "fontSize": 16,
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 32
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "View Login Screen",
                    "backgroundColor": "#4CAF50",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "login"
                            }
                        }
                    ]
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 16
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "View Profile Screen",
                    "backgroundColor": "#FF9800",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "profile"
                            }
                        }
                    ]
                }
            ]
        }
    """.trimIndent()
    
    fun loginScreen(): String = """
        {
            "_beagleType_": "beagle:container",
            "children": [
                {
                    "_beagleType_": "beagle:text",
                    "text": "🔐 Login",
                    "textColor": "#673AB7",
                    "style": {
                        "fontSize": 32,
                        "fontWeight": "BOLD",
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 32
                },
                {
                    "_beagleType_": "beagle:textInput",
                    "placeholder": "Email Address",
                    "type": "EMAIL"
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 16
                },
                {
                    "_beagleType_": "beagle:textInput",
                    "placeholder": "Password",
                    "type": "PASSWORD"
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 24
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "Login",
                    "backgroundColor": "#673AB7",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "success"
                            }
                        }
                    ]
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 16
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "← Back to Home",
                    "backgroundColor": "#757575",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "home"
                            }
                        }
                    ]
                }
            ]
        }
    """.trimIndent()
    
    fun profileScreen(): String = """
        {
            "_beagleType_": "beagle:container",
            "children": [
                {
                    "_beagleType_": "beagle:text",
                    "text": "👤 User Profile",
                    "textColor": "#FF9800",
                    "style": {
                        "fontSize": 28,
                        "fontWeight": "BOLD",
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 24
                },
                {
                    "_beagleType_": "beagle:image",
                    "path": {
                        "url": "https://example.com/avatar.jpg"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 16
                },
                {
                    "_beagleType_": "beagle:text",
                    "text": "John Doe",
                    "style": {
                        "fontSize": 24,
                        "fontWeight": "BOLD",
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 8
                },
                {
                    "_beagleType_": "beagle:text",
                    "text": "john.doe@example.com",
                    "textColor": "#666666",
                    "style": {
                        "fontSize": 16,
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 32
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "Edit Profile",
                    "backgroundColor": "#2196F3",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:alert",
                            "message": "Edit Profile functionality would be implemented here"
                        }
                    ]
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 16
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "← Back to Home",
                    "backgroundColor": "#757575",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "home"
                            }
                        }
                    ]
                }
            ]
        }
    """.trimIndent()
    
    fun successScreen(): String = """
        {
            "_beagleType_": "beagle:container",
            "children": [
                {
                    "_beagleType_": "beagle:text",
                    "text": "✅ Success!",
                    "textColor": "#4CAF50",
                    "style": {
                        "fontSize": 36,
                        "fontWeight": "BOLD",
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 24
                },
                {
                    "_beagleType_": "beagle:text",
                    "text": "You have successfully logged in using Beagle Server-Driven UI!",
                    "style": {
                        "fontSize": 18,
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 32
                },
                {
                    "_beagleType_": "beagle:text",
                    "text": "🎉 This screen was rendered from JSON received from the server, demonstrating the power of Server-Driven UI architecture.",
                    "textColor": "#666666",
                    "style": {
                        "fontSize": 14,
                        "alignment": "CENTER"
                    }
                },
                {
                    "_beagleType_": "beagle:spacer",
                    "size": 40
                },
                {
                    "_beagleType_": "beagle:button",
                    "text": "Start Over",
                    "backgroundColor": "#4CAF50",
                    "onPress": [
                        {
                            "_beagleAction_": "beagle:pushView",
                            "route": {
                                "screen": "home"
                            }
                        }
                    ]
                }
            ]
        }
    """.trimIndent()
}