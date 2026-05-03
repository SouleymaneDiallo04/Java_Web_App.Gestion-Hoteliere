<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Détails de la Réservation</title>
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
        .btn-success { 
            background: #28a745; 
            color: white; 
        }
        .btn-danger { 
            background: #dc3545; 
            color: white; 
        }
        .btn-primary:hover { background: #0056b3; }
        .btn-secondary:hover { background: #545b62; }
        .btn-success:hover { background: #218838; }
        .btn-danger:hover { background: #c82333; }
        .info-box {
            background: #e7f3ff;
            padding: 15px;
            border-radius: 5px;
            margin: 20px 0;
        }
    </style>
</head>
<body>
    <h1>Détails de la Réservation</h1>
    
    <div class="details-container">
        <div class="detail-row">
            <div class="label">ID Réservation</div>
            <div class="value">${reservation.id}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Client</div>
            <div class="value">${reservation.client.nomComplet} (${reservation.client.email})</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Chambre</div>
            <div class="value">
                ${reservation.chambre.numero} (${reservation.chambre.type}) - 
                ${reservation.chambre.prixParNuit}€/nuit
            </div>
        </div>
        
        <div class="detail-row">
            <div class="label">Dates</div>
            <div class="value">
                Arrivée: <fmt:formatDate value="${reservation.dateArrivee}" pattern="dd/MM/yyyy" /> <br>
                Départ: <fmt:formatDate value="${reservation.dateDepart}" pattern="dd/MM/yyyy" /> <br>
                Nombre de nuits: ${nombreNuits}
            </div>
        </div>
        
        <div class="detail-row">
            <div class="label">Prix total du séjour</div>
            <div class="value">${montantTotal} €</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Statut</div>
            <div class="value">${reservation.statut}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Nombre de personnes</div>
            <div class="value">${reservation.nombrePersonnes}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Observations</div>
            <div class="value">${reservation.observations}</div>
        </div>
        
        <div class="detail-row">
            <div class="label">Date de réservation</div>
            <div class="value"><fmt:formatDate value="${reservation.dateReservation}" pattern="dd/MM/yyyy HH:mm" /></div>
        </div>
        
        <div class="info-box">
            <h3>Informations de facturation</h3>
            <p>Une facture a été générée automatiquement pour cette réservation.</p>
            <a href="${pageContext.request.contextPath}/factures/reservation/${reservation.id}" class="btn btn-primary">
                Voir la facture
            </a>
        </div>
        
        <div class="button-group">
            <c:if test="${reservation.statut == 'CONFIRMEE'}">
                <a href="${pageContext.request.contextPath}/reservations/annuler/${reservation.id}" 
                   class="btn btn-danger" onclick="return confirm('Annuler cette réservation?')">Annuler</a>
                <a href="${pageContext.request.contextPath}/reservations/terminer/${reservation.id}" 
                   class="btn btn-success" onclick="return confirm('Terminer cette réservation?')">Terminer</a>
            </c:if>
            <a href="${pageContext.request.contextPath}/reservations/editer/${reservation.id}" class="btn btn-primary">Éditer</a>
            <a href="${pageContext.request.contextPath}/reservations" class="btn btn-secondary">Retour</a>
        </div>
    </div>
</body>
</html>