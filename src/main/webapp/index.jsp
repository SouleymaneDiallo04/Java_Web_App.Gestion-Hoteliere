<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>🏨 Système de Gestion d'Hôtel</title>
    <style>
        body { 
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
            margin: 0; 
            padding: 0; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            min-height: 100vh;
        }
        
        .container { 
            max-width: 1200px; 
            margin: 0 auto; 
            padding: 20px; 
            text-align: center;
        }
        
        .header { 
            padding: 40px 0; 
        }
        
        h1 { 
            font-size: 3em; 
            margin-bottom: 10px; 
            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
        }
        
        .subtitle { 
            font-size: 1.2em; 
            margin-bottom: 40px; 
            opacity: 0.9;
        }
        
        .dashboard { 
            display: grid; 
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); 
            gap: 20px; 
            margin-top: 40px;
        }
        
        .card { 
            background: rgba(255, 255, 255, 0.1); 
            border-radius: 15px; 
            padding: 30px; 
            backdrop-filter: blur(10px); 
            border: 1px solid rgba(255, 255, 255, 0.2);
            transition: transform 0.3s, box-shadow 0.3s;
            cursor: pointer;
        }
        
        .card:hover { 
            transform: translateY(-5px); 
            box-shadow: 0 10px 20px rgba(0,0,0,0.2); 
        }
        
        .card h3 { 
            margin-top: 0; 
            font-size: 1.5em; 
            margin-bottom: 15px;
        }
        
        .card p { 
            font-size: 0.9em; 
            opacity: 0.8; 
            margin-bottom: 20px;
        }
        
        .btn { 
            display: inline-block; 
            padding: 10px 20px; 
            background: white; 
            color: #764ba2; 
            text-decoration: none; 
            border-radius: 25px; 
            font-weight: bold; 
            transition: background 0.3s, color 0.3s;
        }
        
        .btn:hover { 
            background: #f8f9fa; 
            color: #667eea; 
        }
        
        .icon { 
            font-size: 2.5em; 
            margin-bottom: 15px;
        }
        
        .footer { 
            margin-top: 50px; 
            padding: 20px; 
            font-size: 0.9em; 
            opacity: 0.7; 
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🏨 Système de Gestion d'Hôtel</h1>
            <div class="subtitle">
                Application complète de gestion hôtelière - Spring MVC + JPA + MySQL
            </div>
        </div>
        
        <div class="dashboard">
            <div class="card" onclick="location.href='${pageContext.request.contextPath}/chambres'">
                <div class="icon">🛏️</div>
                <h3>Gestion des Chambres</h3>
                <p>Gérez les chambres de l'hôtel, leurs disponibilités et leurs caractéristiques</p>
                <a href="${pageContext.request.contextPath}/chambres" class="btn">Accéder</a>
            </div>
            
            <div class="card" onclick="location.href='${pageContext.request.contextPath}/clients'">
                <div class="icon">👥</div>
                <h3>Gestion des Clients</h3>
                <p>Enregistrez et gérez les informations de vos clients</p>
                <a href="${pageContext.request.contextPath}/clients" class="btn">Accéder</a>
            </div>
            
            <div class="card" onclick="location.href='${pageContext.request.contextPath}/reservations'">
                <div class="icon">📅</div>
                <h3>Gestion des Réservations</h3>
                <p>Créez et suivez les réservations de vos clients</p>
                <a href="${pageContext.request.contextPath}/reservations" class="btn">Accéder</a>
            </div>
            
            <div class="card" onclick="location.href='${pageContext.request.contextPath}/factures'">
                <div class="icon">💰</div>
                <h3>Gestion des Factures</h3>
                <p>Générez et consultez les factures des séjours</p>
                <a href="${pageContext.request.contextPath}/factures" class="btn">Accéder</a>
            </div>
        </div>
        
        <div class="footer">
            <p>Projet MCD 8 - Gestion d'un Hôtel</p>
            <p>Architecture Distribuée et Programmation par Composants - TP Final</p>
            <p>© 2024 - Spring MVC Application</p>
        </div>
    </div>
    
    <script>
        // Animation simple pour les cartes
        document.addEventListener('DOMContentLoaded', function() {
            const cards = document.querySelectorAll('.card');
            cards.forEach((card, index) => {
                card.style.animationDelay = (index * 0.1) + 's';
            });
        });
    </script>
</body>
</html>