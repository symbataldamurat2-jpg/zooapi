package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Zoo Management API</title>
                <style>
                    body { 
                        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
                        margin: 0; 
                        padding: 40px; 
                        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                        min-height: 100vh;
                    }
                    .container { 
                        max-width: 1000px; 
                        margin: 0 auto; 
                        background: white; 
                        padding: 40px; 
                        border-radius: 20px; 
                        box-shadow: 0 20px 60px rgba(0,0,0,0.3);
                    }
                    h1 { 
                        color: #2c3e50; 
                        font-size: 2.5em;
                        margin-bottom: 10px;
                    }
                    .endpoint { 
                        background: #f8f9fa; 
                        padding: 15px; 
                        margin: 10px 0; 
                        border-left: 4px solid #3498db; 
                        border-radius: 8px;
                        font-family: 'Courier New', monospace;
                    }
                    .endpoint a {
                        color: #3498db;
                        text-decoration: none;
                        font-weight: bold;
                    }
                    .endpoint a:hover {
                        text-decoration: underline;
                    }
                    pre {
                        background: #2c3e50;
                        color: #ecf0f1;
                        padding: 20px;
                        border-radius: 10px;
                        overflow-x: auto;
                        font-family: 'Courier New', monospace;
                    }
                    .api-test {
                        margin-top: 30px;
                        padding: 20px;
                        background: #e8f4f8;
                        border-radius: 10px;
                    }
                    .btn {
                        display: inline-block;
                        padding: 12px 24px;
                        background: #3498db;
                        color: white;
                        text-decoration: none;
                        border-radius: 8px;
                        font-weight: bold;
                        margin: 10px 5px;
                        transition: all 0.3s;
                    }
                    .btn:hover {
                        background: #2980b9;
                        transform: translateY(-2px);
                        box-shadow: 0 5px 15px rgba(0,0,0,0.2);
                    }
                    .btn-success {
                        background: #27ae60;
                    }
                    .btn-success:hover {
                        background: #219653;
                    }
                    .form-box {
                        background: #f8f9fa;
                        padding: 25px;
                        border-radius: 15px;
                        margin: 30px 0;
                        border: 2px solid #e0e0e0;
                    }
                    .form-group {
                        margin: 15px 0;
                    }
                    .form-group label {
                        display: block;
                        margin-bottom: 8px;
                        font-weight: 600;
                        color: #555;
                    }
                    .form-group input, .form-group select {
                        width: 100%;
                        padding: 12px;
                        border: 2px solid #ddd;
                        border-radius: 8px;
                        font-size: 16px;
                    }
                    .form-group input:focus, .form-group select:focus {
                        outline: none;
                        border-color: #3498db;
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>🦁 Zoo Management REST API</h1>
                    <p>Welcome to Zoo Management System API!</p>
                    
                    <!-- Кнопки для быстрого перехода -->
                    <div style="margin: 20px 0;">
                        <a href="/api/animals" class="btn">📋 View Animals (JSON)</a>
                        <a href="/api/zookeepers" class="btn">📋 View Keepers (JSON)</a>
                    </div>
                    
                    <!-- Формы для добавления данных ПРЯМО НА СТРАНИЦЕ -->
                    <div class="form-box">
                        <h2>➕ Add New Animal</h2>
                        <form id="animalForm">
                            <div class="form-group">
                                <label for="animalName">Name:</label>
                                <input type="text" id="animalName" placeholder="Leo" required>
                            </div>
                            <div class="form-group">
                                <label for="animalSpecies">Species:</label>
                                <input type="text" id="animalSpecies" placeholder="Lion" required>
                            </div>
                            <div class="form-group">
                                <label for="animalType">Type:</label>
                                <select id="animalType" required>
                                    <option value="">Select type...</option>
                                    <option value="Mammal">Mammal 🦁</option>
                                    <option value="Bird">Bird 🦜</option>
                                </select>
                            </div>
                            <div class="form-group">
                                <label for="animalAge">Age:</label>
                                <input type="number" id="animalAge" value="1" min="0" required>
                            </div>
                            <button type="button" class="btn btn-success" onclick="addAnimal()">Add Animal</button>
                        </form>
                    </div>
                    
                    <!-- Форма для смотрителя -->
                    <div class="form-box">
                        <h2>👨‍⚕️ Add ZooKeeper</h2>
                        <form id="keeperForm">
                            <div class="form-group">
                                <label for="keeperName">Name:</label>
                                <input type="text" id="keeperName" placeholder="John Smith" required>
                            </div>
                            <div class="form-group">
                                <label for="employeeId">Employee ID:</label>
                                <input type="number" id="employeeId" placeholder="1001" min="1" required>
                            </div>
                            <button type="button" class="btn btn-success" onclick="addKeeper()">Add ZooKeeper</button>
                        </form>
                    </div>
                    
                    <h2>📚 Available Endpoints:</h2>
                    
                    <div class="endpoint">
                        <strong>GET</strong> <a href="/api/animals" target="_blank">/api/animals</a> - Get all animals
                    </div>
                    
                    <div class="endpoint">
                        <strong>GET</strong> /api/animals/{name} - Get animal by name
                    </div>
                    
                    <div class="endpoint">
                        <strong>POST</strong> /api/animals - Add new animal
                    </div>
                    
                    <div class="endpoint">
                        <strong>PUT</strong> /api/animals/{name} - Update animal age
                    </div>
                    
                    <div class="endpoint">
                        <strong>DELETE</strong> /api/animals/{name} - Delete animal
                    </div>
                    
                    <div class="endpoint">
                        <strong>GET</strong> <a href="/api/zookeepers" target="_blank">/api/zookeepers</a> - Get all zookeepers
                    </div>
                    
                    <div class="endpoint">
                        <strong>POST</strong> /api/zookeepers - Add new zookeeper
                    </div>
                    
                    <div class="api-test">
                        <h2>🔧 Test with Postman or curl:</h2>
                        <pre>
# Get all animals:
curl http://localhost:8080/api/animals

# Add animal:
curl -X POST http://localhost:8080/api/animals \\
  -H "Content-Type: application/json" \\
  -d '{"name":"Tiger","species":"Panthera tigris","type":"Mammal","age":5}'

# Get all zookeepers:
curl http://localhost:8080/api/zookeepers

# Add zookeeper:
curl -X POST http://localhost:8080/api/zookeepers \\
  -H "Content-Type: application/json" \\
  -d '{"name":"John","employeeId":1001}'
                        </pre>
                    </div>
                    
                    <div id="message" style="margin-top: 20px; padding: 15px; border-radius: 10px; display: none;"></div>
                    
                    <p style="margin-top: 30px; text-align: center; color: #27ae60; font-weight: bold;">
                        ✅ API is running on <a href="http://localhost:8080" style="color: #27ae60;">http://localhost:8080</a>
                    </p>
                </div>
                
                <!-- JavaScript для работы с формами -->
                <script>
                    function addAnimal() {
                        const animal = {
                            name: document.getElementById('animalName').value,
                            species: document.getElementById('animalSpecies').value,
                            type: document.getElementById('animalType').value,
                            age: parseInt(document.getElementById('animalAge').value)
                        };
                        
                        fetch('/api/animals', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify(animal)
                        })
                        .then(response => {
                            if (!response.ok) throw new Error('Network response was not ok');
                            return response.json();
                        })
                        .then(data => {
                            showMessage('✅ Animal added successfully!', 'success');
                            document.getElementById('animalForm').reset();
                        })
                        .catch(error => {
                            showMessage('❌ Error: ' + error.message, 'error');
                        });
                    }
                    
                    function addKeeper() {
                        const keeper = {
                            name: document.getElementById('keeperName').value,
                            employeeId: parseInt(document.getElementById('employeeId').value)
                        };
                        
                        fetch('/api/zookeepers', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify(keeper)
                        })
                        .then(response => {
                            if (!response.ok) throw new Error('Network response was not ok');
                            return response.json();
                        })
                        .then(data => {
                            showMessage('✅ ZooKeeper added successfully!', 'success');
                            document.getElementById('keeperForm').reset();
                        })
                        .catch(error => {
                            showMessage('❌ Error: ' + error.message, 'error');
                        });
                    }
                    
                    function showMessage(text, type) {
                        const messageDiv = document.getElementById('message');
                        messageDiv.textContent = text;
                        messageDiv.style.display = 'block';
                        messageDiv.style.backgroundColor = type === 'success' ? '#d4edda' : '#f8d7da';
                        messageDiv.style.color = type === 'success' ? '#155724' : '#721c24';
                        messageDiv.style.border = type === 'success' ? '1px solid #c3e6cb' : '1px solid #f5c6cb';
                        
                        setTimeout(() => {
                            messageDiv.style.display = 'none';
                        }, 5000);
                    }
                    
                    // Быстрая проверка API при загрузке страницы
                    window.onload = function() {
                        fetch('/api/animals')
                            .then(response => response.json())
                            .then(data => {
                                console.log('API is working! Animals count:', data.length);
                            })
                            .catch(error => {
                                console.warn('API check failed:', error);
                            });
                    };
                </script>
            </body>
            </html>
            """;
    }
}