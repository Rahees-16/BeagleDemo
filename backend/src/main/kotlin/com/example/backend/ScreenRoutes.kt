package com.example.backend

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.screenRoutes() {
    route("/screens") {
        get("/home") {
            call.respond(homeScreen())
        }
        
        get("/login") {
            call.respond(loginScreen())
        }
        
        get("/dashboard") {
            call.respond(dashboardScreen())
        }
    }
    
    route("/api") {
        post("/login") {
            // Simulate login API
            call.respond(mapOf("success" to true, "message" to "Login successful!"))
        }
    }
}

fun homeScreen(): Map<String, Any> {
    return mapOf(
        "_beagleComponent_" to "beagle:container",
        "children" to listOf(
            mapOf(
                "_beagleComponent_" to "beagle:text",
                "text" to "Welcome to Beagle Demo!",
                "styleId" to "title",
                "style" to mapOf(
                    "textColor" to "#333333",
                    "fontSize" to "24",
                    "fontWeight" to "BOLD",
                    "textAlignment" to "CENTER",
                    "margin" to mapOf("bottom" to "20")
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:text",
                "text" to "This screen is dynamically rendered from server JSON!",
                "style" to mapOf(
                    "textColor" to "#666666",
                    "fontSize" to "16",
                    "textAlignment" to "CENTER",
                    "margin" to mapOf("bottom" to "30")
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:button",
                "text" to "Go to Login",
                "style" to mapOf(
                    "backgroundColor" to "#007AFF",
                    "cornerRadius" to "8",
                    "margin" to mapOf("bottom" to "20")
                ),
                "onPress" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:navigate",
                        "route" to mapOf(
                            "url" to "/screens/login"
                        )
                    )
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:button",
                "text" to "Refresh Screen",
                "style" to mapOf(
                    "backgroundColor" to "#34C759",
                    "cornerRadius" to "8"
                ),
                "onPress" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:navigate",
                        "route" to mapOf(
                            "url" to "/screens/home"
                        )
                    )
                )
            )
        ),
        "style" to mapOf(
            "flex" to mapOf("grow" to 1),
            "justifyContent" to "CENTER",
            "alignItems" to "CENTER",
            "padding" to mapOf("all" to "20")
        )
    )
}

fun loginScreen(): Map<String, Any> {
    return mapOf(
        "_beagleComponent_" to "beagle:container",
        "context" to mapOf(
            "id" to "loginContext",
            "value" to mapOf(
                "email" to "",
                "password" to ""
            )
        ),
        "children" to listOf(
            mapOf(
                "_beagleComponent_" to "beagle:text",
                "text" to "Login to Continue",
                "style" to mapOf(
                    "textColor" to "#333333",
                    "fontSize" to "24",
                    "fontWeight" to "BOLD",
                    "textAlignment" to "CENTER",
                    "margin" to mapOf("bottom" to "30")
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:textInput",
                "placeholder" to "Enter your email",
                "value" to "@{loginContext.email}",
                "style" to mapOf(
                    "margin" to mapOf("bottom" to "20"),
                    "padding" to mapOf("all" to "15"),
                    "borderWidth" to "1",
                    "borderColor" to "#CCCCCC",
                    "cornerRadius" to "8"
                ),
                "onChange" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:setContext",
                        "contextId" to "loginContext",
                        "path" to "email",
                        "value" to "@{onChange.value}"
                    )
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:textInput",
                "placeholder" to "Enter your password",
                "type" to "PASSWORD",
                "value" to "@{loginContext.password}",
                "style" to mapOf(
                    "margin" to mapOf("bottom" to "30"),
                    "padding" to mapOf("all" to "15"),
                    "borderWidth" to "1",
                    "borderColor" to "#CCCCCC",
                    "cornerRadius" to "8"
                ),
                "onChange" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:setContext",
                        "contextId" to "loginContext",
                        "path" to "password",
                        "value" to "@{onChange.value}"
                    )
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:button",
                "text" to "Login",
                "style" to mapOf(
                    "backgroundColor" to "#007AFF",
                    "cornerRadius" to "8",
                    "margin" to mapOf("bottom" to "20")
                ),
                "onPress" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:sendRequest",
                        "url" to "/api/login",
                        "method" to "POST",
                        "data" to mapOf(
                            "email" to "@{loginContext.email}",
                            "password" to "@{loginContext.password}"
                        ),
                        "onSuccess" to listOf(
                            mapOf(
                                "_beagleAction_" to "beagle:navigate",
                                "route" to mapOf(
                                    "url" to "/screens/dashboard"
                                )
                            )
                        )
                    )
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:button",
                "text" to "Back to Home",
                "style" to mapOf(
                    "backgroundColor" to "#6C757D",
                    "cornerRadius" to "8"
                ),
                "onPress" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:navigate",
                        "route" to mapOf(
                            "url" to "/screens/home"
                        )
                    )
                )
            )
        ),
        "style" to mapOf(
            "flex" to mapOf("grow" to 1),
            "justifyContent" to "CENTER",
            "alignItems" to "STRETCH",
            "padding" to mapOf("all" to "20")
        )
    )
}

fun dashboardScreen(): Map<String, Any> {
    return mapOf(
        "_beagleComponent_" to "beagle:container",
        "children" to listOf(
            mapOf(
                "_beagleComponent_" to "beagle:text",
                "text" to "🎉 Login Successful!",
                "style" to mapOf(
                    "textColor" to "#28A745",
                    "fontSize" to "24",
                    "fontWeight" to "BOLD",
                    "textAlignment" to "CENTER",
                    "margin" to mapOf("bottom" to "20")
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:text",
                "text" to "Welcome to your dashboard! This screen was loaded dynamically after successful login.",
                "style" to mapOf(
                    "textColor" to "#666666",
                    "fontSize" to "16",
                    "textAlignment" to "CENTER",
                    "margin" to mapOf("bottom" to "30")
                )
            ),
            mapOf(
                "_beagleComponent_" to "beagle:button",
                "text" to "Logout",
                "style" to mapOf(
                    "backgroundColor" to "#DC3545",
                    "cornerRadius" to "8"
                ),
                "onPress" to listOf(
                    mapOf(
                        "_beagleAction_" to "beagle:navigate",
                        "route" to mapOf(
                            "url" to "/screens/home"
                        )
                    )
                )
            )
        ),
        "style" to mapOf(
            "flex" to mapOf("grow" to 1),
            "justifyContent" to "CENTER",
            "alignItems" to "CENTER",
            "padding" to mapOf("all" to "20")
        )
    )
}