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
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>🐘 Zoo Management System - CRUD Interface</title>
                <style>
                    * {
                        margin: 0;
                        padding: 0;
                        box-sizing: border-box;
                        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    }

                    body {
                        background: linear-gradient(135deg, #e8f5e9 0%, #c8e6c9 100%);
                        padding: 25px;
                        min-height: 100vh;
                    }

                    .container {
                        max-width: 1400px;
                        margin: 0 auto;
                        background: rgba(255, 255, 255, 0.95);
                        border-radius: 30px;
                        box-shadow: 0 20px 40px rgba(46, 125, 50, 0.25);
                        padding: 35px;
                        backdrop-filter: blur(10px);
                        border: 1px solid #81c784;
                    }

                    header {
                        text-align: center;
                        margin-bottom: 35px;
                        border-bottom: 4px solid #2e7d32;
                        padding-bottom: 25px;
                        background: linear-gradient(to right, #f1f8e9, #ffffff);
                        border-radius: 20px;
                        padding: 25px;
                    }

                    h1 {
                        color: #1b5e20;
                        font-size: 2.8em;
                        margin-bottom: 15px;
                        text-shadow: 2px 2px 4px rgba(0,0,0,0.1);
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        gap: 15px;
                    }

                    .subtitle {
                        color: #2e7d32;
                        font-size: 1.2em;
                        font-weight: 500;
                        background: #e8f5e9;
                        display: inline-block;
                        padding: 10px 25px;
                        border-radius: 50px;
                        border: 2px solid #4caf50;
                    }

                    .dashboard {
                        display: grid;
                        grid-template-columns: 1fr 1.5fr;
                        gap: 30px;
                    }

                    @media (max-width: 1000px) {
                        .dashboard {
                            grid-template-columns: 1fr;
                        }
                    }

                    .card {
                        background: #ffffff;
                        border-radius: 25px;
                        padding: 30px;
                        box-shadow: 0 8px 20px rgba(46, 125, 50, 0.15);
                        border: 2px solid #a5d6a7;
                        transition: all 0.3s ease;
                    }

                    .card:hover {
                        transform: translateY(-5px);
                        box-shadow: 0 15px 30px rgba(46, 125, 50, 0.25);
                        border-color: #2e7d32;
                    }

                    .card h2 {
                        color: #1b5e20;
                        margin-bottom: 25px;
                        border-left: 6px solid #4caf50;
                        padding-left: 18px;
                        font-size: 1.8em;
                        display: flex;
                        align-items: center;
                        gap: 10px;
                    }

                    .form-group {
                        margin-bottom: 20px;
                    }

                    label {
                        display: block;
                        margin-bottom: 8px;
                        color: #1b5e20;
                        font-weight: 700;
                        font-size: 0.95em;
                        letter-spacing: 0.5px;
                    }

                    input, select {
                        width: 100%;
                        padding: 14px;
                        border: 2.5px solid #c8e6c9;
                        border-radius: 15px;
                        font-size: 15px;
                        transition: all 0.3s;
                        background: #fafdfa;
                    }

                    input:focus, select:focus {
                        outline: none;
                        border-color: #2e7d32;
                        box-shadow: 0 0 0 4px rgba(76, 175, 80, 0.2);
                        background: white;
                    }

                    .btn {
                        background: #2e7d32;
                        color: white;
                        border: none;
                        padding: 14px 28px;
                        border-radius: 50px;
                        font-size: 16px;
                        font-weight: 700;
                        cursor: pointer;
                        transition: all 0.3s;
                        margin-right: 12px;
                        margin-bottom: 12px;
                        display: inline-flex;
                        align-items: center;
                        gap: 8px;
                        border: 2px solid transparent;
                    }

                    .btn:hover {
                        background: #1b5e20;
                        transform: translateY(-3px);
                        box-shadow: 0 8px 20px rgba(27, 94, 32, 0.4);
                        border-color: #a5d6a7;
                    }

                    .btn-green {
                        background: #43a047;
                    }

                    .btn-red {
                        background: #e53935;
                    }

                    .btn-red:hover {
                        background: #c62828;
                    }

                    .btn-blue {
                        background: #1e88e5;
                    }

                    .btn-blue:hover {
                        background: #1565c0;
                    }

                    .table-container {
                        overflow-x: auto;
                        max-height: 450px;
                        overflow-y: auto;
                        border-radius: 18px;
                        border: 2px solid #a5d6a7;
                        background: white;
                    }

                    table {
                        width: 100%;
                        border-collapse: collapse;
                    }

                    th {
                        background: linear-gradient(135deg, #2e7d32, #1b5e20);
                        color: white;
                        padding: 18px;
                        text-align: left;
                        position: sticky;
                        top: 0;
                        font-size: 1.1em;
                    }

                    td {
                        padding: 16px;
                        border-bottom: 1px solid #e8f5e9;
                        color: #1b5e20;
                    }

                    tr:hover {
                        background: #e8f5e9;
                    }

                    .badge {
                        background: #4caf50;
                        color: white;
                        padding: 6px 14px;
                        border-radius: 30px;
                        font-size: 13px;
                        font-weight: 600;
                        display: inline-block;
                    }

                    .response-area {
                        background: #1a3b1a;
                        color: #e8f5e9;
                        padding: 25px;
                        border-radius: 18px;
                        margin-top: 25px;
                        font-family: 'Courier New', monospace;
                        white-space: pre-wrap;
                        border: 3px solid #4caf50;
                        font-size: 14px;
                        line-height: 1.6;
                        box-shadow: inset 0 0 15px rgba(0,0,0,0.3);
                    }

                    .api-status {
                        display: inline-block;
                        width: 16px;
                        height: 16px;
                        background: #4caf50;
                        border-radius: 50%;
                        margin-right: 10px;
                        animation: pulse 1.8s infinite;
                        box-shadow: 0 0 10px #4caf50;
                    }

                    @keyframes pulse {
                        0% { opacity: 1; transform: scale(1); }
                        50% { opacity: 0.7; transform: scale(1.1); }
                        100% { opacity: 1; transform: scale(1); }
                    }

                    .tabs {
                        display: flex;
                        margin-bottom: 30px;
                        gap: 15px;
                        flex-wrap: wrap;
                    }

                    .tab {
                        padding: 14px 32px;
                        background: #f1f8e9;
                        border: 2px solid #a5d6a7;
                        border-radius: 50px;
                        color: #1b5e20;
                        font-size: 1.1em;
                        font-weight: 700;
                        cursor: pointer;
                        transition: all 0.3s;
                        display: flex;
                        align-items: center;
                        gap: 8px;
                    }

                    .tab.active {
                        background: #2e7d32;
                        color: white;
                        border-color: #1b5e20;
                        box-shadow: 0 5px 15px rgba(46, 125, 50, 0.4);
                    }

                    .tab:hover {
                        background: #4caf50;
                        color: white;
                    }

                    .endpoint-badge {
                        background: #e8f5e9;
                        padding: 8px 16px;
                        border-radius: 30px;
                        font-size: 13px;
                        color: #1b5e20;
                        border: 2px solid #4caf50;
                        display: inline-block;
                        margin: 6px;
                        font-weight: 600;
                        letter-spacing: 0.5px;
                    }

                    .zoo-stats {
                        display: grid;
                        grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
                        gap: 20px;
                        margin-bottom: 25px;
                    }

                    .stat-card {
                        background: linear-gradient(135deg, #e8f5e9, #c8e6c9);
                        padding: 20px;
                        border-radius: 18px;
                        text-align: center;
                        border: 2px solid #81c784;
                    }

                    .stat-number {
                        font-size: 2.2em;
                        font-weight: 800;
                        color: #1b5e20;
                    }

                    .stat-label {
                        color: #2e7d32;
                        font-weight: 600;
                        margin-top: 8px;
                    }

                    .loading {
                        display: inline-block;
                        width: 20px;
                        height: 20px;
                        border: 3px solid #f3f3f3;
                        border-top: 3px solid #2e7d32;
                        border-radius: 50%;
                        animation: spin 1s linear infinite;
                    }

                    @keyframes spin {
                        0% { transform: rotate(0deg); }
                        100% { transform: rotate(360deg); }
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <header>
                        <h1>
                            <span class="api-status"></span>
                            🦁 Zoo Management System
                        </h1>
                        <div style="display: flex; justify-content: center; gap: 20px; align-items: center;">
                            <span class="subtitle">🐾 REST API CRUD Interface</span>
                            <span class="badge">Version 1.0</span>
                        </div>
                    </header>

                    <div class="zoo-stats">
                        <div class="stat-card">
                            <div class="stat-number" id="animalCount">0</div>
                            <div class="stat-label">🐘 Animals</div>
                        </div>
                        <div class="stat-card">
                            <div class="stat-number" id="keeperCount">0</div>
                            <div class="stat-label">🧑‍🌾 Keepers</div>
                        </div>
                        <div class="stat-card">
                            <div class="stat-number" id="avgAge">0</div>
                            <div class="stat-label">📊 Average Age</div>
                        </div>
                    </div>

                    <div class="tabs">
                        <button class="tab active" onclick="showTab('animals')">
                            <span>🐘</span> Animals
                        </button>
                        <button class="tab" onclick="showTab('zookeepers')">
                            <span>🧑‍🌾</span> Zoo Keepers
                        </button>
                        <button class="tab" onclick="showTab('api')">
                            <span>📚</span> API Documentation
                        </button>
                    </div>

                    <!-- Animals Tab -->
                    <div id="animals-tab" class="dashboard">
                        <div>
                            <div class="card">
                                <h2>
                                    <span>➕</span> Add Animal
                                </h2>
                                <div class="form-group">
                                    <label>📌 Animal Name</label>
                                    <input type="text" id="animalName" placeholder="e.g. Leo">
                                </div>
                                <div class="form-group">
                                    <label>🔬 Species</label>
                                    <input type="text" id="animalSpecies" placeholder="e.g. Lion">
                                </div>
                                <div class="form-group">
                                    <label>📅 Age</label>
                                    <input type="number" id="animalAge" placeholder="5">
                                </div>
                                <div class="form-group">
                                    <label>🐅 Type</label>
                                    <select id="animalType">
                                        <option value="Mammal">🐕 Mammal</option>
                                        <option value="Bird">🦜 Bird</option>
                                    </select>
                                </div>
                                <button class="btn btn-green" onclick="addAnimal()">
                                    <span>✅</span> Add Animal
                                </button>
                                <button class="btn" onclick="loadAnimals()">
                                    <span>🔄</span> Refresh List
                                </button>
                            </div>

                            <div class="card">
                                <h2>
                                    <span>📝</span> Management
                                </h2>
                                <div class="form-group">
                                    <label>✏️ Update Age</label>
                                    <input type="text" id="updateAnimalName" placeholder="Animal name">
                                    <input type="number" id="updateAnimalAge" placeholder="New age" style="margin-top: 10px;">
                                </div>
                                <button class="btn btn-blue" onclick="updateAnimalAge()">
                                    <span>🔄</span> Update Age
                                </button>
                                <div class="form-group" style="margin-top: 25px;">
                                    <label>🗑️ Delete Animal</label>
                                    <input type="text" id="deleteAnimalName" placeholder="Animal name">
                                </div>
                                <button class="btn btn-red" onclick="deleteAnimal()">
                                    <span>❌</span> Delete
                                </button>
                            </div>
                        </div>

                        <div>
                            <div class="card">
                                <h2>
                                    <span>📋</span> Animals List
                                </h2>
                                <div class="table-container">
                                    <table id="animalsTable">
                                        <thead>
                                            <tr>
                                                <th>Name</th>
                                                <th>Species</th>
                                                <th>Age</th>
                                                <th>Type</th>
                                                <th>Sound</th>
                                                <th>Actions</th>
                                            </tr>
                                        </thead>
                                        <tbody id="animalsTableBody">
                                            <tr>
                                                <td colspan="6" style="text-align: center; padding: 30px;">
                                                    <div class="loading" style="margin: 0 auto 10px;"></div>
                                                    <br>Loading data...
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- ZooKeepers Tab -->
                    <div id="zookeepers-tab" class="dashboard" style="display: none;">
                        <div>
                            <div class="card">
                                <h2>
                                    <span>➕</span> Add Zoo Keeper
                                </h2>
                                <div class="form-group">
                                    <label>👤 Keeper Name</label>
                                    <input type="text" id="keeperName" placeholder="e.g. John Smith">
                                </div>
                                <div class="form-group">
                                    <label>🆔 Employee ID</label>
                                    <input type="number" id="keeperEmployeeId" placeholder="12345">
                                </div>
                                <button class="btn btn-green" onclick="addZooKeeper()">
                                    <span>✅</span> Add Keeper
                                </button>
                                <button class="btn" onclick="loadZooKeepers()">
                                    <span>🔄</span> Refresh List
                                </button>
                            </div>
                        </div>

                        <div>
                            <div class="card">
                                <h2>
                                    <span>📋</span> Zoo Keepers List
                                </h2>
                                <div class="table-container">
                                    <table>
                                        <thead>
                                            <tr>
                                                <th>Name</th>
                                                <th>Employee ID</th>
                                            </tr>
                                        </thead>
                                        <tbody id="keepersTableBody">
                                            <tr>
                                                <td colspan="2" style="text-align: center; padding: 30px;">
                                                    <div class="loading" style="margin: 0 auto 10px;"></div>
                                                    <br>Loading data...
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- API Documentation Tab -->
                    <div id="api-tab" style="display: none;">
                        <div class="card">
                            <h2>
                                <span>📚</span> API Endpoints
                            </h2>
                            <div style="display: grid; gap: 20px;">
                                <div style="background: #e8f5e9; padding: 25px; border-radius: 18px;">
                                    <h3 style="color: #1b5e20; margin-bottom: 20px;">🐘 Animals</h3>
                                    <div class="endpoint-badge">GET /api/animals</div> - Get all animals<br>
                                    <div class="endpoint-badge">GET /api/animals/{name}</div> - Find animal by name<br>
                                    <div class="endpoint-badge">POST /api/animals</div> - Add new animal<br>
                                    <div class="endpoint-badge">PUT /api/animals/{name}</div> - Update animal age<br>
                                    <div class="endpoint-badge">DELETE /api/animals/{name}</div> - Delete animal<br>
                                </div>
                                <div style="background: #e8f5e9; padding: 25px; border-radius: 18px;">
                                    <h3 style="color: #1b5e20; margin-bottom: 20px;">🧑‍🌾 Zoo Keepers</h3>
                                    <div class="endpoint-badge">GET /api/zookeepers</div> - Get all keepers<br>
                                    <div class="endpoint-badge">POST /api/zookeepers</div> - Add new keeper<br>
                                </div>
                                <div style="background: #e8f5e9; padding: 25px; border-radius: 18px;">
                                    <h3 style="color: #1b5e20; margin-bottom: 20px;">📦 JSON Examples</h3>
                                    <pre style="background: #1a3b1a; color: #e8f5e9; padding: 20px; border-radius: 12px;">
{
  "name": "Leo",
  "species": "Lion",
  "type": "Mammal",
  "age": 5
}

{
  "name": "John Smith",
  "employeeId": 12345
}</pre>
                                </div>
                                <div style="background: #e8f5e9; padding: 25px; border-radius: 18px;">
                                    <h3 style="color: #1b5e20; margin-bottom: 20px;">⚡ OOP Principles</h3>
                                    <ul style="list-style-type: none; padding: 0;">
                                        <li style="margin-bottom: 12px;">✅ <strong>Encapsulation</strong> - Private fields with getters</li>
                                        <li style="margin-bottom: 12px;">✅ <strong>Inheritance</strong> - Animal → Mammal/Bird</li>
                                        <li style="margin-bottom: 12px;">✅ <strong>Polymorphism</strong> - getSound() method</li>
                                        <li style="margin-bottom: 12px;">✅ <strong>Abstraction</strong> - Abstract Animal class</li>
                                    </ul>
                                </div>
                                <div style="background: #e8f5e9; padding: 25px; border-radius: 18px;">
                                    <h3 style="color: #1b5e20; margin-bottom: 20px;">🔌 JDBC Connection</h3>
                                    <pre style="background: #1a3b1a; color: #e8f5e9; padding: 20px; border-radius: 12px;">
PostgreSQL Database: JAVA
Tables: Animal, ZooKeeper
CRUD operations via JDBC</pre>
                                </div>
                            </div>
                        </div>
                    </div>

                    <!-- Response Area -->
                    <div style="margin-top: 30px;">
                        <div class="card">
                            <h2 style="display: flex; align-items: center; gap: 10px;">
                                <span>📡</span> Server Response
                                <span style="font-size: 14px; font-weight: normal; color: #2e7d32;" id="responseTime"></span>
                            </h2>
                            <div id="response" class="response-area">
                                🟢 System ready. Execute your request...
                            </div>
                        </div>
                    </div>
                </div>

                <script>
                    // Show/hide tabs
                    function showTab(tabName) {
                        const tabs = document.querySelectorAll('.tab');
                        tabs.forEach(t => t.classList.remove('active'));
                        
                        if (tabName === 'animals') {
                            document.getElementById('animals-tab').style.display = 'grid';
                            document.getElementById('zookeepers-tab').style.display = 'none';
                            document.getElementById('api-tab').style.display = 'none';
                            tabs[0].classList.add('active');
                            loadAnimals();
                        } else if (tabName === 'zookeepers') {
                            document.getElementById('animals-tab').style.display = 'none';
                            document.getElementById('zookeepers-tab').style.display = 'grid';
                            document.getElementById('api-tab').style.display = 'none';
                            tabs[1].classList.add('active');
                            loadZooKeepers();
                        } else if (tabName === 'api') {
                            document.getElementById('animals-tab').style.display = 'none';
                            document.getElementById('zookeepers-tab').style.display = 'none';
                            document.getElementById('api-tab').style.display = 'block';
                            tabs[2].classList.add('active');
                        }
                    }

                    // Load animals on page load
                    window.onload = function() {
                        loadAnimals();
                        loadZooKeepers();
                    };

                    // Load all animals
                    function loadAnimals() {
                        const tbody = document.getElementById('animalsTableBody');
                        tbody.innerHTML = '<tr><td colspan="6" style="text-align: center; padding: 30px;"><div class="loading" style="margin: 0 auto 10px;"></div><br>Loading animals...</td></tr>';
                        
                        fetch('/api/animals')
                            .then(response => response.json())
                            .then(animals => {
                                if (animals.length === 0) {
                                    tbody.innerHTML = '<tr><td colspan="6" style="text-align: center; padding: 30px;">🐾 No animals found</td></tr>';
                                    document.getElementById('animalCount').innerText = '0';
                                    document.getElementById('avgAge').innerText = '0';
                                    return;
                                }
                                
                                let html = '';
                                let totalAge = 0;
                                
                                animals.forEach(animal => {
                                    totalAge += animal.age;
                                    html += `<tr>
                                        <td><strong>${animal.name}</strong></td>
                                        <td>${animal.species}</td>
                                        <td>${animal.age}</td>
                                        <td><span class="badge">${animal.sound === 'Roar!' ? '🐕 Mammal' : '🦜 Bird'}</span></td>
                                        <td>${animal.sound}</td>
                                        <td>
                                            <button class="btn" style="padding: 6px 12px; font-size: 12px;" onclick="fillUpdateForm('${animal.name}')">✏️ Edit</button>
                                            <button class="btn btn-red" style="padding: 6px 12px; font-size: 12px;" onclick="deleteAnimalByName('${animal.name}')">❌</button>
                                        </td>
                                    </tr>`;
                                });
                                
                                tbody.innerHTML = html;
                                document.getElementById('animalCount').innerText = animals.length;
                                document.getElementById('avgAge').innerText = (totalAge / animals.length).toFixed(1);
                                showResponse('✅ Animals loaded successfully', 'success');
                            })
                            .catch(error => {
                                tbody.innerHTML = '<tr><td colspan="6" style="text-align: center; padding: 30px; color: #e53935;">❌ Error loading animals</td></tr>';
                                showResponse('❌ Error: ' + error.message, 'error');
                            });
                    }

                    // Load all zoo keepers
                    function loadZooKeepers() {
                        const tbody = document.getElementById('keepersTableBody');
                        
                        fetch('/api/zookeepers')
                            .then(response => response.json())
                            .then(keepers => {
                                if (keepers.length === 0) {
                                    tbody.innerHTML = '<tr><td colspan="2" style="text-align: center; padding: 30px;">🧑‍🌾 No keepers found</td></tr>';
                                    document.getElementById('keeperCount').innerText = '0';
                                    return;
                                }
                                
                                let html = '';
                                keepers.forEach(keeper => {
                                    html += `<tr>
                                        <td><strong>${keeper.name}</strong></td>
                                        <td>${keeper.id}</td>
                                    </tr>`;
                                });
                                
                                tbody.innerHTML = html;
                                document.getElementById('keeperCount').innerText = keepers.length;
                            })
                            .catch(error => {
                                tbody.innerHTML = '<tr><td colspan="2" style="text-align: center; padding: 30px; color: #e53935;">❌ Error loading keepers</td></tr>';
                            });
                    }

                    // Add new animal
                    function addAnimal() {
                        const name = document.getElementById('animalName').value;
                        const species = document.getElementById('animalSpecies').value;
                        const age = document.getElementById('animalAge').value;
                        const type = document.getElementById('animalType').value;

                        if (!name || !species || !age) {
                            showResponse('❌ Please fill all fields', 'error');
                            return;
                        }

                        const animal = {
                            name: name,
                            species: species,
                            type: type,
                            age: parseInt(age)
                        };

                        fetch('/api/animals', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify(animal)
                        })
                        .then(response => {
                            if (!response.ok) {
                                return response.text().then(text => { throw new Error(text) });
                            }
                            return response.json();
                        })
                        .then(data => {
                            showResponse('✅ Animal added successfully: ' + data.name, 'success');
                            loadAnimals();
                            // Clear form
                            document.getElementById('animalName').value = '';
                            document.getElementById('animalSpecies').value = '';
                            document.getElementById('animalAge').value = '';
                        })
                        .catch(error => {
                            showResponse('❌ Error adding animal: ' + error.message, 'error');
                        });
                    }

                    // Update animal age
                    function updateAnimalAge() {
                        const name = document.getElementById('updateAnimalName').value;
                        const newAge = document.getElementById('updateAnimalAge').value;

                        if (!name || !newAge) {
                            showResponse('❌ Please fill all fields', 'error');
                            return;
                        }

                        fetch('/api/animals/' + encodeURIComponent(name), {
                            method: 'PUT',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify({
                                newAge: parseInt(newAge)
                            })
                        })
                        .then(response => {
                            if (!response.ok) {
                                return response.text().then(text => { throw new Error(text) });
                            }
                            return response.text();
                        })
                        .then(data => {
                            showResponse('✅ ' + data, 'success');
                            loadAnimals();
                            // Clear form
                            document.getElementById('updateAnimalName').value = '';
                            document.getElementById('updateAnimalAge').value = '';
                        })
                        .catch(error => {
                            showResponse('❌ Error updating age: ' + error.message, 'error');
                        });
                    }

                    // Delete animal
                    function deleteAnimal() {
                        const name = document.getElementById('deleteAnimalName').value;

                        if (!name) {
                            showResponse('❌ Please enter animal name', 'error');
                            return;
                        }

                        deleteAnimalByName(name);
                        document.getElementById('deleteAnimalName').value = '';
                    }

                    function deleteAnimalByName(name) {
                        fetch('/api/animals/' + encodeURIComponent(name), {
                            method: 'DELETE'
                        })
                        .then(response => {
                            if (!response.ok) {
                                return response.text().then(text => { throw new Error(text) });
                            }
                            return response.text();
                        })
                        .then(data => {
                            showResponse('✅ ' + data, 'success');
                            loadAnimals();
                        })
                        .catch(error => {
                            showResponse('❌ Error deleting animal: ' + error.message, 'error');
                        });
                    }

                    // Add zoo keeper
                    function addZooKeeper() {
                        const name = document.getElementById('keeperName').value;
                        const employeeId = document.getElementById('keeperEmployeeId').value;

                        if (!name || !employeeId) {
                            showResponse('❌ Please fill all fields', 'error');
                            return;
                        }

                        const keeper = {
                            name: name,
                            employeeId: parseInt(employeeId)
                        };

                        fetch('/api/zookeepers', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify(keeper)
                        })
                        .then(response => {
                            if (!response.ok) {
                                return response.text().then(text => { throw new Error(text) });
                            }
                            return response.json();
                        })
                        .then(data => {
                            showResponse('✅ Keeper added successfully: ' + data.name, 'success');
                            loadZooKeepers();
                            // Clear form
                            document.getElementById('keeperName').value = '';
                            document.getElementById('keeperEmployeeId').value = '';
                        })
                        .catch(error => {
                            showResponse('❌ Error adding keeper: ' + error.message, 'error');
                        });
                    }

                    // Fill update form
                    function fillUpdateForm(name) {
                        document.getElementById('updateAnimalName').value = name;
                        document.getElementById('updateAnimalAge').focus();
                    }

                    // Show response
                    function showResponse(message, type) {
                        const responseDiv = document.getElementById('response');
                        const timeSpan = document.getElementById('responseTime');
                        
                        const now = new Date();
                        const timeStr = now.toLocaleTimeString();
                        timeSpan.innerText = '[' + timeStr + ']';
                        
                        if (type === 'error') {
                            responseDiv.innerHTML = '🔴 ' + message;
                            responseDiv.style.background = '#3b1a1a';
                            responseDiv.style.borderColor = '#e53935';
                        } else {
                            responseDiv.innerHTML = '🟢 ' + message;
                            responseDiv.style.background = '#1a3b1a';
                            responseDiv.style.borderColor = '#4caf50';
                        }
                    }

                    // Initial load
                    loadAnimals();
                    loadZooKeepers();
                </script>
            </body>
            </html>
            """;
    }
}