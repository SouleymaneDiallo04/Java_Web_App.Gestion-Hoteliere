<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Gestion des Services Supplémentaires</title>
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
        .edit { background: #ffc107; color: black; }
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
    <h1>🛎️ Gestion des Services Supplémentaires</h1>
    
    <div class="menu">
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/services">Tous les services</a>
        <c:if test="${not empty facture}">
            <a href="${pageContext.request.contextPath}/services/nouveau/${facture.id}">Nouveau service</a>
            <a href="${pageContext.request.contextPath}/factures/details/${facture.id}">Retour à la facture</a>
        </c:if>
    </div>
    
    <c:if test="${not empty facture}">
        <div class="stats">
            <h3>Facture ${facture.numeroFacture}</h3>
            <p>Client: ${facture.reservation.client.nomComplet} | Total services: ${totalFacture} €</p>
        </div>
    </c:if>
    
    <div class="search-form">
        <h3>Rechercher des services</h3>
        <form method="get" action="${pageContext.request.contextPath}/services/rechercher">
            <select name="type">
                <option value="">Tous les types</option>
                <option value="PETIT_DEJEUNER">Petit déjeuner</option>
                <option value="DEJEUNER">Déjeuner</option>
                <option value="DINER">Dîner</option>
                <option value="SPA">SPA</option>
                <option value="MINIBAR">Minibar</option>
                <option value="BLANCHISSERIE">Blanchisserie</option>
                <option value="PARKING">Parking</option>
                <option value="EXCURSION">Excursion</option>
                <option value="ROOM_SERVICE">Room service</option>
            </select>
            <button type="submit">Rechercher</button>
        </form>
    </div>
    
    <h2>Liste des Services</h2>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Description</th>
                <th>Prix</th>
                <th>Date</th>
                <th>Facture</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="service" items="${services}">
                <tr>
                    <td>${service.id}</td>
                    <td>${service.type}</td>
                    <td>${service.description}</td>
                    <td>${service.prix} €</td>
                    <td><fmt:formatDate value="${service.dateService}" pattern="dd/MM/yyyy" /></td>
                    <td>${service.facture.numeroFacture}</td>
                    <td class="actions">
                        <a class="edit" href="${pageContext.request.contextPath}/services/editer/${service.id}">Éditer</a>
                        <a class="delete" href="${pageContext.request.contextPath}/services/supprimer/${service.id}" 
                           onclick="return confirm('Supprimer ce service?')">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty services}">
        <p style="text-align: center; margin-top: 20px; color: #666;">
            Aucun service trouvé.
        </p>
    </c:if>
</body>
</html>