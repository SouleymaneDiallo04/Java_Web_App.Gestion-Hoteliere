<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Gestion des Clients</title>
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
        .actions a { 
            margin-right: 10px; 
            text-decoration: none; 
            padding: 5px 10px; 
            border-radius: 3px; 
        }
        .edit { background: #28a745; color: white; }
        .delete { background: #dc3545; color: white; }
        .details { background: #17a2b8; color: white; }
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
    <h1>👥 Gestion des Clients</h1>
    
    <div class="menu">
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/clients">Tous les clients</a>
        <a href="${pageContext.request.contextPath}/clients/nouveau">Nouveau client</a>
    </div>
    
    <div class="stats">
        <h3>Statistiques</h3>
        <p>Total: ${total} clients</p>
    </div>
    
    <div class="search-form">
        <h3>Rechercher un client</h3>
        <form method="get" action="${pageContext.request.contextPath}/clients/rechercher">
            <input type="text" name="nom" placeholder="Nom">
            <input type="text" name="prenom" placeholder="Prénom">
            <button type="submit">Rechercher</button>
        </form>
    </div>
    
    <h2>Liste des Clients</h2>
    
    <c:if test="${not empty param.error}">
        <div style="color: red; padding: 10px; background: #ffe6e6; border-radius: 5px;">
            ${param.error}
        </div>
    </c:if>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Email</th>
                <th>Téléphone</th>
                <th>CIN</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="client" items="${clients}">
                <tr>
                    <td>${client.id}</td>
                    <td>${client.nom}</td>
                    <td>${client.prenom}</td>
                    <td>${client.email}</td>
                    <td>${client.telephone}</td>
                    <td>${client.cin}</td>
                    <td class="actions">
                        <a class="details" href="${pageContext.request.contextPath}/clients/details/${client.id}">Détails</a>
                        <a class="edit" href="${pageContext.request.contextPath}/clients/editer/${client.id}">Éditer</a>
                        <a class="delete" href="${pageContext.request.contextPath}/clients/supprimer/${client.id}" 
                           onclick="return confirm('Voulez-vous vraiment supprimer ce client?')">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty clients}">
        <p style="text-align: center; margin-top: 20px; color: #666;">
            Aucun client trouvé.
        </p>
    </c:if>
</body>
</html>