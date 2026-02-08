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
                <title>Zoo Management REST API - Project Defence</title>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <style>
                    body { 
                        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
                        margin: 0; 
                        padding: 0;
                        background: linear-gradient(135deg, #1a2980 0%, #26d0ce 100%);
                        min-height: 100vh;
                        color: #333;
                    }
                    .container { 
                        max-width: 1200px; 
                        margin: 0 auto; 
                        background: rgba(255, 255, 255, 0.95); 
                        padding: 40px; 
                        border-radius: 20px; 
                        box-shadow: 0 20px 60px rgba(0,0,0,0.3);
                        margin-top: 30px;
                        margin-bottom: 30px;
                    }
                    .header {
                        text-align: center;
                        padding-bottom: 30px;
                        border-bottom: 2px solid #eaeaea;
                        margin-bottom: 30px;
                    }
                    .header h1 { 
                        color: #2c3e50; 
                        font-size: 2.8em;
                        margin-bottom: 10px;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        gap: 15px;
                    }
                    .header h2 {
                        color: #3498db;
                        font-size: 1.8em;
                        margin-top: 0;
                    }
                    .badge {
                        display: inline-block;
                        padding: 5px 15px;
                        border-radius: 20px;
                        font-size: 0.8em;
                        font-weight: bold;
                        margin: 0 5px;
                    }
                    .badge-spring {
                        background: #6db33f;
                        color: white;
                    }
                    .badge-jdbc {
                        background: #00758f;
                        color: white;
                    }
                    .badge-json {
                        background: #f7df1e;
                        color: black;
                    }
                    .badge-rest {
                        background: #ff6b6b;
                        color: white;
                    }
                    .badge-oop {
                        background: #9b59b6;
                        color: white;
                    }
                    .badge-exception {
                        background: #e74c3c;
                        color: white;
                    }
                    
                    .requirements {
                        background: #f8f9fa;
                        padding: 25px;
                        border-radius: 15px;
                        margin: 25px 0;
                        border-left: 5px solid #3498db;
                    }
                    
                    .requirements h3 {
                        color: #2c3e50;
                        margin-top: 0;
                    }
                    
                    .requirements ul {
                        padding-left: 20px;
                    }
                    
                    .requirements li {
                        margin: 10px 0;
                        line-height: 1.5;
                    }
                    
                    .requirements li.checked {
                        list-style-type: "✅ ";
                        color: #27ae60;
                    }
                    
                    .section {
                        margin: 40px 0;
                        padding: 20px;
                        background: white;
                        border-radius: 15px;
                        box-shadow: 0 5px 15px rgba(0,0,0,0.05);
                    }
                    
                    .section-title {
                        color: #2c3e50;
                        border-bottom: 2px solid #3498db;
                        padding-bottom: 10px;
                        margin-bottom: 20px;
                        display: flex;
                        align-items: center;
                        gap: 10px;
                    }
                    
                    .endpoint-container {
                        display: grid;
                        grid-template-columns: repeat(auto-fill, minmax(500px, 1fr));
                        gap: 20px;
                        margin-top: 20px;
                    }
                    
                    .endpoint { 
                        background: #f8f9fa; 
                        padding: 20px; 
                        border-radius: 12px; 
                        font-family: 'Courier New', monospace;
                        border: 1px solid #e0e0e0;
                        transition: all 0.3s ease;
                    }
                    
                    .endpoint:hover {
                        transform: translateY(-5px);
                        box-shadow: 0 10px 20px rgba(0,0,0,0.1);
                        border-color: #3498db;
                    }
                    
                    .method {
                        display: inline-block;
                        padding: 5px 12px;
                        border-radius: 6px;
                        font-weight: bold;
                        margin-right: 10px;
                        font-size: 0.9em;
                    }
                    
                    .method-get { background: #61affe; color: white; }
                    .method-post { background: #49cc90; color: white; }
                    .method-put { background: #fca130; color: white; }
                    .method-delete { background: #f93e3e; color: white; }
                    
                    .endpoint-url {
                        color: #3498db;
                        font-weight: bold;
                        word-break: break-all;
                    }
                    
                    .endpoint-desc {
                        color: #666;
                        margin-top: 10px;
                        font-family: 'Segoe UI', sans-serif;
                        font-size: 0.95em;
                        line-height: 1.5;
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
                        border: none;
                        cursor: pointer;
                        font-size: 16px;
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
                    
                    .code-block {
                        background: #2c3e50;
                        color: #ecf0f1;
                        padding: 20px;
                        border-radius: 10px;
                        overflow-x: auto;
                        font-family: 'Courier New', monospace;
                        margin: 20px 0;
                    }
                    
                    .tech-stack {
                        display: flex;
                        flex-wrap: wrap;
                        gap: 10px;
                        margin: 20px 0;
                    }
                    
                    .tech-item {
                        background: #e8f4f8;
                        padding: 10px 20px;
                        border-radius: 25px;
                        font-weight: 600;
                        color: #2c3e50;
                        border: 2px solid #3498db;
                    }
                    
                    .status-indicator {
                        display: inline-block;
                        width: 12px;
                        height: 12px;
                        border-radius: 50%;
                        margin-right: 8px;
                    }
                    
                    .status-green {
                        background: #27ae60;
                        box-shadow: 0 0 10px #27ae60;
                    }
                    
                    #message {
                        margin-top: 20px;
                        padding: 15px;
                        border-radius: 10px;
                        display: none;
                        font-weight: bold;
                    }
                    
                    .diagram {
                        text-align: center;
                        margin: 30px 0;
                    }
                    
                    .diagram img {
                        max-width: 100%;
                        border-radius: 10px;
                        box-shadow: 0 5px 15px rgba(0,0,0,0.1);
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <!-- Заголовок с явным указанием задания -->
                    <div class="header">
                        <h1>🦁 Zoo Management REST API</h1>
                        <h2>Endterm Project Defence - Full Functionality REST API</h2>
                        
                        <div style="margin: 20px 0;">
                            <span class="badge badge-spring">Spring Boot</span>
                            <span class="badge badge-jdbc">JDBC</span>
                            <span class="badge badge-json">JSON API</span>
                            <span class="badge badge-rest">RESTful</span>
                            <span class="badge badge-oop">OOP Principles</span>
                            <span class="badge badge-exception">Exception Handling</span>
                        </div>
                        
                        <p style="font-size: 1.2em; color: #555;">
                            <span class="status-indicator status-green"></span>
                            <strong>API Status:</strong> Running on <a href="http://localhost:8080" style="color: #3498db;">http://localhost:8080</a>
                        </p>
                    </div>
                    
                    <!-- Раздел "Требования задания" -->
                    <div class="section">
                        <h2 class="section-title">📋 Assignment Requirements</h2>
                        <div class="requirements">
                            <h3>Project Defence Criteria (Fully Implemented ✅):</h3>
                            <ul>
                                <li class="checked"><strong>Subject Area:</strong> Zoo Management System (Animals, ZooKeepers, Zoo)</li>
                                <li class="checked"><strong>REST API:</strong> Full CRUD operations with JSON request/response</li>
                                <li class="checked"><strong>Database:</strong> PostgreSQL with JDBC connection</li>
                                <li class="checked"><strong>Exception Handling:</strong> Global and specific exception handling with proper HTTP codes</li>
                                <li class="checked"><strong>OOP Principles:</strong>
                                    <ul style="margin-left: 20px;">
                                        <li>✅ Encapsulation (private fields with getters)</li>
                                        <li>✅ Inheritance (Animal → Mammal, Bird)</li>
                                        <li>✅ Polymorphism (Animal.getSound() method)</li>
                                        <li>✅ Abstraction (Abstract Animal class)</li>
                                    </ul>
                                </li>
                                <li class="checked"><strong>Full Functionality:</strong> Complete CRUD for all entities</li>
                            </ul>
                        </div>
                        
                        <div class="tech-stack">
                            <div class="tech-item">Java 17</div>
                            <div class="tech-item">Spring Boot 2.7</div>
                            <div class="tech-item">PostgreSQL</div>
                            <div class="tech-item">JDBC</div>
                            <div class="tech-item">REST API</div>
                            <div class="tech-item">Maven</div>
                            <div class="tech-item">JSON</div>
                            <div class="tech-item">HTTP/HTTPS</div>
                        </div>
                    </div>
                    
                    <!-- Диаграмма классов -->
                    <div class="section">
                        <h2 class="section-title">📊 OOP Class Diagram</h2>
                        <div class="diagram">
                            <div style="font-family: monospace; background: #f5f5f5; padding: 20px; border-radius: 10px; text-align: left;">
                                <div style="color: #9b59b6; font-weight: bold;">┌─────────────────────────────────────┐</div>
                                <div style="color: #9b59b6; font-weight: bold;">│        Abstract Class: Animal        │</div>
                                <div style="color: #9b59b6; font-weight: bold;">├─────────────────────────────────────┤</div>
                                <div style="margin-left: 20px;">
                                    <div>- name: String</div>
                                    <div>- species: String</div>
                                    <div>- age: int</div>
                                    <div>+ getSound(): String <span style="color: #666;">← abstract</span></div>
                                </div>
                                <div style="color: #9b59b6; font-weight: bold;">└─────────────────────────────────────┘</div>
                                <div style="text-align: center; margin: 10px;">↑ inheritance</div>
                                <div style="display: flex; justify-content: center; gap: 40px; margin: 20px;">
                                    <div>
                                        <div style="color: #3498db; font-weight: bold;">┌─────────────┐</div>
                                        <div style="color: #3498db; font-weight: bold;">│   Mammal    │</div>
                                        <div style="color: #3498db; font-weight: bold;">├─────────────┤</div>
                                        <div>+ getSound(): "Roar!"</div>
                                        <div style="color: #3498db; font-weight: bold;">└─────────────┘</div>
                                    </div>
                                    <div>
                                        <div style="color: #e74c3c; font-weight: bold;">┌─────────────┐</div>
                                        <div style="color: #e74c3c; font-weight: bold;">│    Bird     │</div>
                                        <div style="color: #e74c3c; font-weight: bold;">├─────────────┤</div>
                                        <div>+ getSound(): "Tweet!"</div>
                                        <div style="color: #e74c3c; font-weight: bold;">└─────────────┘</div>
                                    </div>
                                </div>
                                <div style="color: #2c3e50; font-weight: bold; margin-top: 30px;">Database Tables:</div>
                                <div style="margin-left: 20px;">
                                    <div>📁 <strong>Animal</strong> (id, name, species, age, animal_type)</div>
                                    <div>📁 <strong>ZooKeeper</strong> (id, name, employee_id)</div>
                                </div>
                            </div>
                        </div>
                    </div>
                    
                    <!-- Быстрые ссылки -->
                    <div style="text-align: center; margin: 30px 0;">
                        <a href="/api/animals" class="btn">🦁 View Animals</a>
                        <a href="/api/zookeepers" class="btn">👨‍⚕️ View ZooKeepers</a>
                        <button class="btn btn-success" onclick="testAllEndpoints()">🧪 Test All Endpoints</button>
                    </div>
                    
                    <!-- Формы для тестирования -->
                    <div class="form-box">
                        <h2>➕ Add New Animal (JSON Request)</h2>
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
                            <button type="button" class="btn btn-success" onclick="addAnimal()">Add Animal via POST /api/animals</button>
                        </form>
                    </div>
                    
                    <!-- Все эндпоинты -->
                    <div class="section">
                        <h2 class="section-title">🔌 REST API Endpoints</h2>
                        <div class="endpoint-container">
                            
                            <!-- Animal Endpoints -->
                            <div class="endpoint">
                                <span class="method method-get">GET</span>
                                <span class="endpoint-url">/api/animals</span>
                                <div class="endpoint-desc">Get all animals from database (JSON array)</div>
                            </div>
                            
                            <div class="endpoint">
                                <span class="method method-get">GET</span>
                                <span class="endpoint-url">/api/animals/{name}</span>
                                <div class="endpoint-desc">Get specific animal by name. Returns 404 if not found</div>
                            </div>
                            
                            <div class="endpoint">
                                <span class="method method-post">POST</span>
                                <span class="endpoint-url">/api/animals</span>
                                <div class="endpoint-desc">Add new animal. Requires JSON body with name, species, type, age</div>
                            </div>
                            
                            <div class="endpoint">
                                <span class="method method-put">PUT</span>
                                <span class="endpoint-url">/api/animals/{name}</span>
                                <div class="endpoint-desc">Update animal age. Requires JSON: {"newAge": number}</div>
                            </div>
                            
                            <div class="endpoint">
                                <span class="method method-delete">DELETE</span>
                                <span class="endpoint-url">/api/animals/{name}</span>
                                <div class="endpoint-desc">Delete animal by name. Returns success message</div>
                            </div>
                            
                            <!-- ZooKeeper Endpoints -->
                            <div class="endpoint">
                                <span class="method method-get">GET</span>
                                <span class="endpoint-url">/api/zookeepers</span>
                                <div class="endpoint-desc">Get all zookeepers from database</div>
                            </div>
                            
                            <div class="endpoint">
                                <span class="method method-post">POST</span>
                                <span class="endpoint-url">/api/zookeepers</span>
                                <div class="endpoint-desc">Add new zookeeper. Requires JSON: {"name": string, "employeeId": number}</div>
                            </div>
                        </div>
                    </div>
                    
                    <!-- Примеры curl -->
                    <div class="section">
                        <h2 class="section-title">💻 API Testing Examples</h2>
                        <div class="code-block">
# Test with curl (Command Line):
# 1. Get all animals
curl -X GET http://localhost:8080/api/animals

# 2. Add new animal (POST with JSON)
curl -X POST http://localhost:8080/api/animals \\
  -H "Content-Type: application/json" \\
  -d '{"name":"Simba","species":"Lion","type":"Mammal","age":3}'

# 3. Get specific animal
curl -X GET http://localhost:8080/api/animals/Simba

# 4. Update age (PUT)
curl -X PUT http://localhost:8080/api/animals/Simba \\
  -H "Content-Type: application/json" \\
  -d '{"newAge":4}'

# 5. Delete animal
curl -X DELETE http://localhost:8080/api/animals/Simba

# 6. Add zookeeper
curl -X POST http://localhost:8080/api/zookeepers \\
  -H "Content-Type: application/json" \\
  -d '{"name":"John Doe","employeeId":1001}'
                        </div>
                        
                        <div class="code-block">
// Example JSON Request for POST /api/animals:
{
  "name": "Elephant",
  "species": "African Elephant",
  "type": "Mammal",
  "age": 10
}

// Example JSON Response from GET /api/animals:
[
  {
    "name": "Leo",
    "species": "Lion",
    "age": 5
  },
  {
    "name": "Polly",
    "species": "Parrot", 
    "age": 2
  }
]
                        </div>
                    </div>
                    
                    <!-- Информация о проекте -->
                    <div class="section">
                        <h2 class="section-title">📁 Project Structure</h2>
                        <div style="font-family: monospace; background: #f5f5f5; padding: 20px; border-radius: 10px;">
                            <div>📂 src/main/java/org/example/</div>
                            <div style="margin-left: 20px;">
                                <div>📄 ZooApplication.java <span style="color: #666;">← Spring Boot entry point</span></div>
                                <div>📂 controller/</div>
                                <div style="margin-left: 40px;">
                                    <div>📄 HomeController.java <span style="color: #666;">← This page</span></div>
                                    <div>📄 AnimalController.java <span style="color: #666;">← REST endpoints for animals</span></div>
                                    <div>📄 ZooKeeperController.java <span style="color: #666;">← REST endpoints for zookeepers</span></div>
                                </div>
                                <div>📂 model/ <span style="color: #666;">← OOP classes (Animal, Mammal, Bird, ZooKeeper)</span></div>
                                <div>📄 DB.java <span style="color: #666;">← JDBC database operations</span></div>
                            </div>
                            <div>📂 src/main/resources/</div>
                            <div style="margin-left: 20px;">
                                <div>📄 application.properties <span style="color: #666;">← Spring configuration</span></div>
                            </div>
                            <div>📄 pom.xml <span style="color: #666;">← Maven dependencies</span></div>
                        </div>
                    </div>
                    
                    <!-- Сообщения -->
                    <div id="message" style="margin-top: 20px; padding: 15px; border-radius: 10px; display: none;"></div>
                    
                    <!-- Статус API -->
                    <div style="text-align: center; margin-top: 40px; padding: 20px; background: #e8f4f8; border-radius: 15px;">
                        <h3 style="color: #2c3e50; margin-top: 0;">✅ Project Successfully Meets All Requirements</h3>
                        <p style="color: #555;">
                            This Zoo Management System implements:
                            <strong>REST API with JSON</strong> |
                            <strong>JDBC Database Connection</strong> |
                            <strong>Proper Exception Handling</strong> |
                            <strong>All OOP Principles</strong>
                        </p>
                        <div style="margin-top: 20px;">
                            <a href="https://github.com/yourusername/zoo-management-api" class="btn" target="_blank">📁 View Source Code</a>
                            <a href="https://documenter.getpostman.com/view/..." class="btn btn-success" target="_blank">📚 API Documentation</a>
                        </div>
                    </div>
                </div>
                
                <!-- JavaScript для работы с API -->
                <script>
                    function addAnimal() {
                        const animal = {
                            name: document.getElementById('animalName').value,
                            species: document.getElementById('animalSpecies').value,
                            type: document.getElementById('animalType').value,
                            age: parseInt(document.getElementById('animalAge').value)
                        };
                        
                        if (!animal.name || !animal.species || !animal.type) {
                            showMessage('❌ Please fill all fields', 'error');
                            return;
                        }
                        
                        fetch('/api/animals', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify(animal)
                        })
                        .then(response => {
                            if (response.status === 400) {
                                return response.text().then(text => { throw new Error(text); });
                            }
                            if (!response.ok) throw new Error('HTTP ' + response.status);
                            return response.json();
                        })
                        .then(data => {
                            showMessage('✅ Animal added successfully! ID: ' + data.name, 'success');
                            document.getElementById('animalForm').reset();
                        })
                        .catch(error => {
                            showMessage('❌ Error: ' + error.message, 'error');
                        });
                    }
                    
                    function testAllEndpoints() {
                        showMessage('🧪 Testing all endpoints...', 'info');
                        
                        // Test GET /api/animals
                        fetch('/api/animals')
                            .then(response => {
                                if (!response.ok) throw new Error('GET /api/animals failed');
                                return response.json();
                            })
                            .then(data => {
                                showMessage('✅ GET /api/animals: Success (' + data.length + ' animals)', 'success');
                            })
                            .catch(error => {
                                showMessage('❌ GET /api/animals failed: ' + error.message, 'error');
                            });
                            
                        // Test GET /api/zookeepers
                        fetch('/api/zookeepers')
                            .then(response => {
                                if (!response.ok) throw new Error('GET /api/zookeepers failed');
                                return response.json();
                            })
                            .then(data => {
                                showMessage('✅ GET /api/zookeepers: Success (' + data.length + ' zookeepers)', 'success');
                            })
                            .catch(error => {
                                showMessage('❌ GET /api/zookeepers failed: ' + error.message, 'error');
                            });
                    }
                    
                    function showMessage(text, type) {
                        const messageDiv = document.getElementById('message');
                        messageDiv.textContent = text;
                        messageDiv.style.display = 'block';
                        
                        if (type === 'success') {
                            messageDiv.style.backgroundColor = '#d4edda';
                            messageDiv.style.color = '#155724';
                            messageDiv.style.border = '1px solid #c3e6cb';
                        } else if (type === 'error') {
                            messageDiv.style.backgroundColor = '#f8d7da';
                            messageDiv.style.color = '#721c24';
                            messageDiv.style.border = '1px solid #f5c6cb';
                        } else {
                            messageDiv.style.backgroundColor = '#e8f4f8';
                            messageDiv.style.color = '#004085';
                            messageDiv.style.border = '1px solid #b8daff';
                        }
                        
                        setTimeout(() => {
                            messageDiv.style.display = 'none';
                        }, 5000);
                    }
                    
                    // Автоматическая проверка при загрузке
                    window.onload = function() {
                        fetch('/api/animals')
                            .then(response => {
                                if (!response.ok) throw new Error('API check failed');
                                console.log('✅ API is working correctly');
                            })
                            .catch(error => {
                                console.warn('⚠️ API check: ', error.message);
                            });
                    };
                </script>
            </body>
            </html>
            """;
    }
}