package com.example.beagledemo

import com.google.gson.JsonObject
import com.google.gson.JsonParser

object LocalScreenData {
    
    fun parseScreen(json: String): JsonObject {
        return JsonParser.parseString(json).asJsonObject
    }
    
    fun homeScreen(): String {
        return """
        {
            "type": "screen",
            "title": "Server-Driven UI Demo",
            "children": [
                {
                    "type": "text",
                    "text": "🚀 Server-Driven UI Demo",
                    "style": {
                        "fontSize": 24,
                        "color": "#2196F3",
                        "textAlign": "center",
                        "marginBottom": 30
                    }
                },
                {
                    "type": "text",
                    "text": "This entire UI is rendered from JSON data! No hardcoded layouts.",
                    "style": {
                        "fontSize": 16,
                        "color": "#666666",
                        "textAlign": "center",
                        "marginBottom": 40
                    }
                },
                {
                    "type": "button",
                    "text": "Go to Login Screen",
                    "action": {
                        "type": "navigate",
                        "screen": "login"
                    },
                    "style": {
                        "marginBottom": 20
                    }
                },
                {
                    "type": "button",
                    "text": "Show Toast Message",
                    "action": {
                        "type": "showToast",
                        "message": "This action was defined in JSON!"
                    },
                    "style": {
                        "marginBottom": 20
                    }
                },
                {
                    "type": "spacer"
                },
                {
                    "type": "text",
                    "text": "Key Benefits:",
                    "style": {
                        "fontSize": 18,
                        "color": "#333333",
                        "textAlign": "center",
                        "marginBottom": 15
                    }
                },
                {
                    "type": "text",
                    "text": "• No app store releases for UI changes\n• A/B testing capabilities\n• Cross-platform consistency\n• Dynamic layouts from server",
                    "style": {
                        "fontSize": 14,
                        "color": "#777777",
                        "textAlign": "center"
                    }
                }
            ]
        }
        """.trimIndent()
    }
    
    fun loginScreen(): String {
        return """
        {
            "type": "screen",
            "title": "Login",
            "children": [
                {
                    "type": "text",
                    "text": "🔐 Login Screen",
                    "style": {
                        "fontSize": 24,
                        "color": "#4CAF50",
                        "textAlign": "center",
                        "marginBottom": 30
                    }
                },
                {
                    "type": "text",
                    "text": "This login form is completely defined by server JSON",
                    "style": {
                        "fontSize": 16,
                        "color": "#666666",
                        "textAlign": "center",
                        "marginBottom": 40
                    }
                },
                {
                    "type": "input",
                    "placeholder": "Enter your email",
                    "inputType": "email"
                },
                {
                    "type": "spacer"
                },
                {
                    "type": "input",
                    "placeholder": "Enter your password",
                    "inputType": "password"
                },
                {
                    "type": "spacer"
                },
                {
                    "type": "button",
                    "text": "Login",
                    "action": {
                        "type": "navigate",
                        "screen": "success"
                    },
                    "style": {
                        "marginBottom": 20
                    }
                },
                {
                    "type": "button",
                    "text": "Back to Home",
                    "action": {
                        "type": "navigate",
                        "screen": "home"
                    }
                }
            ]
        }
        """.trimIndent()
    }
    
    fun successScreen(): String {
        return """
        {
            "type": "screen",
            "title": "Success",
            "children": [
                {
                    "type": "text",
                    "text": "🎉 Success!",
                    "style": {
                        "fontSize": 28,
                        "color": "#FF9800",
                        "textAlign": "center",
                        "marginBottom": 30
                    }
                },
                {
                    "type": "text",
                    "text": "You successfully navigated between server-driven screens!",
                    "style": {
                        "fontSize": 18,
                        "color": "#333333",
                        "textAlign": "center",
                        "marginBottom": 40
                    }
                },
                {
                    "type": "text",
                    "text": "In a real app, this JSON would come from your backend server. You could:",
                    "style": {
                        "fontSize": 16,
                        "color": "#666666",
                        "textAlign": "center",
                        "marginBottom": 30
                    }
                },
                {
                    "type": "text",
                    "text": "✓ Update UI without app store releases\n✓ A/B test different layouts\n✓ Personalize UI per user\n✓ Add new features instantly",
                    "style": {
                        "fontSize": 14,
                        "color": "#777777",
                        "textAlign": "center",
                        "marginBottom": 40
                    }
                },
                {
                    "type": "button",
                    "text": "Back to Home",
                    "action": {
                        "type": "navigate",
                        "screen": "home"
                    }
                }
            ]
        }
        """.trimIndent()
    }
}