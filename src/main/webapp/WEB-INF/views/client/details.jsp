<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Détails du Client</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .details-container { 
            max-width: 800px; 
            margin: 20px auto; 
            padding: 20px; 
            border: 1px solid #ddd; 
            border-radius: 5px; 
            background: #f9f9f9; 
        }
        .detail-row { 
            margin-bottom: 15px; 
            padding-bottom: 15px; 
            border-bottom: 1px solid #eee; 
        }
        .label { 
            font-weight: bold; 
            color: #555; 
        }
        .value { 
            margin-top: 5px; 
            color: #333; 
        }
        .button-group { 
            margin-top: 20px; 
            text-align: center; 
        }
        .btn { 
            padding: 10px 20px; 
            border: none; 
            border-radius: 4px; 
            cursor: pointer; 
            text-decoration: none; 
            display: inline-block; 
        }
        .btn-primary { 
            background: #007bff; 
            color: white; 
        }
        .btn-secondary { 
            background: #6c757d; 
            color: white; 
        }
        .btn-primary:hover { background: #0056b3; }
        .btn-secondary:hover { background: #545b62; }
        .reservations-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        .reservations-table th, .reservations-table td {
            border: 1px solid #ddd;
            padding: 8px;
        }
        .reservations-table th {
            background-color: #f2f2f2;
        }
    </style>
</head>
<body>
    <h1>Détails du Client</h1>
    
    <div class="details-container">
        <div class="detail-row">
            <div class="label">ID</div>
            <div class="value">${client.id}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Nom</div>
            <div class="value">${client.nom}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Prénom</div>
            <div class="value">${client.prenom}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Email</div>
            <div class="value">${client.email}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Téléphone</div>
            <div class="value">${client.telephone}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Adresse</div>
            <div class="value">${client.adresse}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">CIN</div>
            <div class="value">${client.cin}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Nombre de réservations</div>
            <div class="value">${client.reservations.size()}</div>
        </div>
        
        <h3>Réservations du client</h3>
        <c:choose>
            <c:when test="${not empty client.reservations}">
                <table class="reservations-table">
                    <thead>
                        <tr>
                            <th>ID Réservation</th>
                            <th>Chambre</th>
                            <th>Date d'arrivée</th>
                            <th>Date de départ</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="reservation" items="${client.reservations}">
                            <tr>
                                <td>${reservation.id}</td>
                                <td>${reservation.chambre.numero}</td>
                                <td>${reservation.dateArrivee}</td>
                                <td>${reservation.dateDepart}</td>
                                <td>${reservation.statut}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <p>Aucune réservation.</p>
            </c:otherwise>
        </c:choose>
        
        <div class="button-group">
            <a href="${pageContext.request.contextPath}/clients/editer/${client.id}" class="btn btn-primary">Éditer</a>
            <a href="${pageContext.request.contextPath}/clients" class="btn btn-secondary">Retour</a>
        </div>
    </div>
</body>
</html>