<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Gestion des Chambres</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .menu { margin: 20px 0; }
        .menu a { 
            display: inline-block; 
            margin: 5px; 
            padding: 10px 15px; 
            background: #007bff; 
            color: white; 
            text-decoration: none; 
            border-radius: 5px; 
        }
        .menu a:hover { background: #0056b3; }
        table { 
            width: 100%; 
            border-collapse: collapse; 
            margin-top: 20px; 
        }
        th, td { 
            border: 1px solid #ddd; 
            padding: 12px; 
            text-align: left; 
        }
        th { 
            background-color: #f2f2f2; 
            font-weight: bold; 
        }
        tr:hover { background-color: #f5f5f5; }
        .disponible { color: green; font-weight: bold; }
        .occupee { color: red; font-weight: bold; }
        .actions a { 
            margin-right: 10px; 
            text-decoration: none; 
            padding: 5px 10px; 
            border-radius: 3px; 
        }
        .edit { background: #28a745; color: white; }
        .delete { background: #dc3545; color: white; }
        .stats { 
            background: #f8f9fa; 
            padding: 15px; 
            border-radius: 5px; 
            margin: 20px 0; 
        }
        .search-form { 
            margin: 20px 0; 
            padding: 15px; 
            background: #e9ecef; 
            border-radius: 5px; 
        }
    </style>
</head>
<body>
    <h1>🏨 Gestion des Chambres</h1>
    
    <div class="menu">
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/chambres">Toutes les chambres</a>
        <a href="${pageContext.request.contextPath}/chambres/disponibles">Chambres disponibles</a>
        <a href="${pageContext.request.contextPath}/chambres/occupees">Chambres occupées</a>
        <a href="${pageContext.request.contextPath}/chambres/nouveau">Nouvelle chambre</a>
    </div>
    
    <div class="stats">
        <h3>Statistiques</h3>
        <p>Total: ${total} chambres | Disponibles: ${disponibles} | Occupées: ${occupees}</p>
    </div>
    
    <div class="search-form">
        <h3>Rechercher par type</h3>
        <form method="get" action="${pageContext.request.contextPath}/chambres/rechercher">
            <select name="type">
                <option value="">Tous les types</option>
                <option value="Simple">Simple</option>
                <option value="Double">Double</option>
                <option value="Suite">Suite</option>
                <option value="Familiale">Familiale</option>
            </select>
            <button type="submit">Rechercher</button>
        </form>
    </div>
    
    <h2>Liste des Chambres</h2>
    
    <c:if test="${not empty error}">
        <div style="color: red; padding: 10px; background: #ffe6e6; border-radius: 5px;">
            ${error}
        </div>
    </c:if>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Numéro</th>
                <th>Type</th>
                <th>Prix/Nuit</th>
                <th>Statut</th>
                <th>Description</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="chambre" items="${chambres}">
                <tr>
                    <td>${chambre.id}</td>
                    <td>${chambre.numero}</td>
                    <td>${chambre.type}</td>
                    <td>${chambre.prixParNuit} €</td>
                    <td class="${chambre.disponible ? 'disponible' : 'occupee'}">
                        ${chambre.disponible ? 'Disponible' : 'Occupée'}
                    </td>
                    <td>${chambre.description}</td>
                    <td class="actions">
                        <a class="edit" href="${pageContext.request.contextPath}/chambres/editer/${chambre.id}">Éditer</a>
                        <a class="delete" href="${pageContext.request.contextPath}/chambres/supprimer/${chambre.id}" 
                           onclick="return confirm('Voulez-vous vraiment supprimer cette chambre?')">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty chambres}">
        <p style="text-align: center; margin-top: 20px; color: #666;">
            Aucune chambre trouvée.
        </p>
    </c:if>
</body>
</html>