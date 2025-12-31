#!/usr/bin/env python3
"""
Simple Python backend server for Beagle Demo
Alternative to the Kotlin/Ktor backend
"""

from flask import Flask, jsonify
from flask_cors import CORS

app = Flask(__name__)
CORS(app)  # Enable CORS for all domains

def home_screen():
    return {
        "_beagleComponent_": "beagle:container",
        "children": [
            {
                "_beagleComponent_": "beagle:text",
                "text": "Welcome to Beagle Demo!",
                "styleId": "title",
                "style": {
                    "textColor": "#333333",
                    "fontSize": "24",
                    "fontWeight": "BOLD",
                    "textAlignment": "CENTER",
                    "margin": {"bottom": "20"}
                }
            },
            {
                "_beagleComponent_": "beagle:text",
                "text": "This screen is dynamically rendered from server JSON!",
                "style": {
                    "textColor": "#666666",
                    "fontSize": "16",
                    "textAlignment": "CENTER",
                    "margin": {"bottom": "30"}
                }
            },
            {
                "_beagleComponent_": "beagle:button",
                "text": "Go to Login",
                "style": {
                    "backgroundColor": "#007AFF",
                    "cornerRadius": "8",
                    "margin": {"bottom": "20"}
                },
                "onPress": [
                    {
                        "_beagleAction_": "beagle:navigate",
                        "route": {"url": "/screens/login"}
                    }
                ]
            },
            {
                "_beagleComponent_": "beagle:button",
                "text": "Refresh Screen",
                "style": {
                    "backgroundColor": "#34C759",
                    "cornerRadius": "8"
                },
                "onPress": [
                    {
                        "_beagleAction_": "beagle:navigate",
                        "route": {"url": "/screens/home"}
                    }
                ]
            }
        ],
        "style": {
            "flex": {"grow": 1},
            "justifyContent": "CENTER",
            "alignItems": "CENTER",
            "padding": {"all": "20"}
        }
    }

def login_screen():
    return {
        "_beagleComponent_": "beagle:container",
        "context": {
            "id": "loginContext",
            "value": {
                "email": "",
                "password": ""
            }
        },
        "children": [
            {
                "_beagleComponent_": "beagle:text",
                "text": "Login to Continue",
                "style": {
                    "textColor": "#333333",
                    "fontSize": "24",
                    "fontWeight": "BOLD",
                    "textAlignment": "CENTER",
                    "margin": {"bottom": "30"}
                }
            },
            {
                "_beagleComponent_": "beagle:textInput",
                "placeholder": "Enter your email",
                "value": "@{loginContext.email}",
                "style": {
                    "margin": {"bottom": "20"},
                    "padding": {"all": "15"},
                    "borderWidth": "1",
                    "borderColor": "#CCCCCC",
                    "cornerRadius": "8"
                },
                "onChange": [
                    {
                        "_beagleAction_": "beagle:setContext",
                        "contextId": "loginContext",
                        "path": "email",
                        "value": "@{onChange.value}"
                    }
                ]
            },
            {
                "_beagleComponent_": "beagle:textInput",
                "placeholder": "Enter your password",
                "type": "PASSWORD",
                "value": "@{loginContext.password}",
                "style": {
                    "margin": {"bottom": "30"},
                    "padding": {"all": "15"},
                    "borderWidth": "1",
                    "borderColor": "#CCCCCC",
                    "cornerRadius": "8"
                },
                "onChange": [
                    {
                        "_beagleAction_": "beagle:setContext",
                        "contextId": "loginContext",
                        "path": "password",
                        "value": "@{onChange.value}"
                    }
                ]
            },
            {
                "_beagleComponent_": "beagle:button",
                "text": "Login",
                "style": {
                    "backgroundColor": "#007AFF",
                    "cornerRadius": "8",
                    "margin": {"bottom": "20"}
                },
                "onPress": [
                    {
                        "_beagleAction_": "beagle:sendRequest",
                        "url": "/api/login",
                        "method": "POST",
                        "data": {
                            "email": "@{loginContext.email}",
                            "password": "@{loginContext.password}"
                        },
                        "onSuccess": [
                            {
                                "_beagleAction_": "beagle:navigate",
                                "route": {"url": "/screens/dashboard"}
                            }
                        ]
                    }
                ]
            },
            {
                "_beagleComponent_": "beagle:button",
                "text": "Back to Home",
                "style": {
                    "backgroundColor": "#6C757D",
                    "cornerRadius": "8"
                },
                "onPress": [
                    {
                        "_beagleAction_": "beagle:navigate",
                        "route": {"url": "/screens/home"}
                    }
                ]
            }
        ],
        "style": {
            "flex": {"grow": 1},
            "justifyContent": "CENTER",
            "alignItems": "STRETCH",
            "padding": {"all": "20"}
        }
    }

def dashboard_screen():
    return {
        "_beagleComponent_": "beagle:container",
        "children": [
            {
                "_beagleComponent_": "beagle:text",
                "text": "🎉 Login Successful!",
                "style": {
                    "textColor": "#28A745",
                    "fontSize": "24",
                    "fontWeight": "BOLD",
                    "textAlignment": "CENTER",
                    "margin": {"bottom": "20"}
                }
            },
            {
                "_beagleComponent_": "beagle:text",
                "text": "Welcome to your dashboard! This screen was loaded dynamically after successful login.",
                "style": {
                    "textColor": "#666666",
                    "fontSize": "16",
                    "textAlignment": "CENTER",
                    "margin": {"bottom": "30"}
                }
            },
            {
                "_beagleComponent_": "beagle:button",
                "text": "Logout",
                "style": {
                    "backgroundColor": "#DC3545",
                    "cornerRadius": "8"
                },
                "onPress": [
                    {
                        "_beagleAction_": "beagle:navigate",
                        "route": {"url": "/screens/home"}
                    }
                ]
            }
        ],
        "style": {
            "flex": {"grow": 1},
            "justifyContent": "CENTER",
            "alignItems": "CENTER",
            "padding": {"all": "20"}
        }
    }

@app.route('/screens/home')
def get_home():
    return jsonify(home_screen())

@app.route('/screens/login')
def get_login():
    return jsonify(login_screen())

@app.route('/screens/dashboard')
def get_dashboard():
    return jsonify(dashboard_screen())

@app.route('/api/login', methods=['POST'])
def login_api():
    return jsonify({"success": True, "message": "Login successful!"})

if __name__ == '__main__':
    print("Starting Beagle Demo Backend Server...")
    print("Server will be available at: http://localhost:8080")
    print("\nEndpoints:")
    print("- GET  /screens/home")
    print("- GET  /screens/login")
    print("- GET  /screens/dashboard")
    print("- POST /api/login")
    print("\nPress Ctrl+C to stop the server")
    
    app.run(host='0.0.0.0', port=8080, debug=True)