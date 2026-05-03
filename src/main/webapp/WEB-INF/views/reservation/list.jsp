<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Gestion des Réservations</title>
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
        .confirm { background: #28a745; color: white; }
        .cancel { background: #dc3545; color: white; }
        .edit { background: #ffc107; color: black; }
        .delete { background: #6c757d; color: white; }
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
        .status-confirmee { color: green; font-weight: bold; }
        .status-annulee { color: red; font-weight: bold; }
        .status-terminee { color: blue; font-weight: bold; }
    </style>
</head>
<body>
    <h1>📅 Gestion des Réservations</h1>
    
    <div class="menu">
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/reservations">Toutes les réservations</a>
        <a href="${pageContext.request.contextPath}/reservations/actives">Réservations actives</a>
        <a href="${pageContext.request.contextPath}/reservations/nouveau">Nouvelle réservation</a>
    </div>
    
    <div class="stats">
        <h3>Statistiques</h3>
        <p>Total: ${total} réservations | Actives: ${actives} | Annulées: ${annulees} | Terminées: ${terminees}</p>
    </div>
    
    <div class="search-form">
        <h3>Rechercher des réservations</h3>
        <form method="get" action="${pageContext.request.contextPath}/reservations/rechercher">
            <input type="date" name="dateDebut" placeholder="Date début">
            <input type="date" name="dateFin" placeholder="Date fin">
            <select name="statut">
                <option value="">Tous les statuts</option>
                <option value="CONFIRMEE">Confirmée</option>
                <option value="ANNULEE">Annulée</option>
                <option value="TERMINEE">Terminée</option>
            </select>
            <button type="submit">Rechercher</button>
        </form>
    </div>
    
    <h2>Liste des Réservations</h2>
    
    <c:if test="${not empty param.error}">
        <div style="color: red; padding: 10px; background: #ffe6e6; border-radius: 5px;">
            ${param.error}
        </div>
    </c:if>
    
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Client</th>
                <th>Chambre</th>
                <th>Date arrivée</th>
                <th>Date départ</th>
                <th>Nuits</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="reservation" items="${reservations}">
                <tr>
                    <td>${reservation.id}</td>
                    <td>${reservation.client.nomComplet}</td>
                    <td>${reservation.chambre.numero} (${reservation.chambre.type})</td>
                    <td><fmt:formatDate value="${reservation.dateArrivee}" pattern="dd/MM/yyyy" /></td>
                    <td><fmt:formatDate value="${reservation.dateDepart}" pattern="dd/MM/yyyy" /></td>
                    <td>${reservation.nombreNuits}</td>
                    <td class="status-${reservation.statut.toLowerCase()}">${reservation.statut}</td>
                    <td class="actions">
                        <a class="details" href="${pageContext.request.contextPath}/reservations/details/${reservation.id}">Détails</a>
                        <c:if test="${reservation.statut == 'CONFIRMEE'}">
                            <a class="cancel" href="${pageContext.request.contextPath}/reservations/annuler/${reservation.id}" 
                               onclick="return confirm('Annuler cette réservation?')">Annuler</a>
                            <a class="edit" href="${pageContext.request.contextPath}/reservations/editer/${reservation.id}">Éditer</a>
                        </c:if>
                        <a class="delete" href="${pageContext.request.contextPath}/reservations/supprimer/${reservation.id}" 
                           onclick="return confirm('Supprimer cette réservation?')">Supprimer</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty reservations}">
        <p style="text-align: center; margin-top: 20px; color: #666;">
            Aucune réservation trouvée.
        </p>
    </c:if>
</body>
</html>