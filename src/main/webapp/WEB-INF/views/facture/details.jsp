<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Détails de la Facture</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .details-container { 
            max-width: 900px; 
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
        .btn-primary:hover { background: #0056b3; }
        .btn-secondary:hover { background: #545b62; }
        .btn-success:hover { background: #218838; }
        .services-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        .services-table th, .services-table td {
            border: 1px solid #ddd;
            padding: 8px;
        }
        .services-table th {
            background-color: #f2f2f2;
        }
        .total-row {
            font-weight: bold;
            background-color: #e9ecef;
        }
        .invoice-header {
            text-align: center;
            margin-bottom: 30px;
        }
        .invoice-header h2 {
            color: #333;
        }
    </style>
</head>
<body>
    <div class="details-container">
        <div class="invoice-header">
            <h2>Facture Hôtel</h2>
            <p>Numéro: ${facture.numeroFacture}</p>
            <p>Date: <fmt:formatDate value="${facture.dateFacture}" pattern="dd/MM/yyyy" /></p>
        </div>
        
        <div class="detail-row">
            <div class="label">Client</div>
            <div class="value">
                ${facture.reservation.client.nomComplet} <br>
                ${facture.reservation.client.email} <br>
                ${facture.reservation.client.telephone}
            </div>
        </div>
        
        <div class="detail-row">
            <div class="label">Réservation</div>
            <div class="value">
                Chambre: ${facture.reservation.chambre.numero} (${facture.reservation.chambre.type}) <br>
                Dates: <fmt:formatDate value="${facture.reservation.dateArrivee}" pattern="dd/MM/yyyy" /> 
                au <fmt:formatDate value="${facture.reservation.dateDepart}" pattern="dd/MM/yyyy" /> <br>
                Nombre de nuits: ${facture.reservation.nombreNuits}
            </div>
        </div>
        
        <h3>Détails de la facture</h3>
        <table class="services-table">
            <thead>
                <tr>
                    <th>Description</th>
                    <th>Prix unitaire</th>
                    <th>Quantité</th>
                    <th>Total</th>
                </tr>
            </thead>
            <tbody>
                <!-- Chambre -->
                <tr>
                    <td>Séjour chambre ${facture.reservation.chambre.numero}</td>
                    <td>${facture.reservation.chambre.prixParNuit} €</td>
                    <td>${facture.reservation.nombreNuits} nuits</td>
                    <td>${facture.montantChambre} €</td>
                </tr>
                
                <!-- Services supplémentaires -->
                <c:forEach var="service" items="${services}">
                    <tr>
                        <td>${service.type} - ${service.description}</td>
                        <td>${service.prix} €</td>
                        <td>1</td>
                        <td>${service.prix} €</td>
                    </tr>
                </c:forEach>
                
                <!-- Total -->
                <tr class="total-row">
                    <td colspan="3" style="text-align: right;">Total</td>
                    <td>${facture.montantTotal} €</td>
                </tr>
            </tbody>
        </table>
        
        <div class="detail-row">
            <div class="label">Statut de paiement</div>
            <div class="value">${facture.statutPaiement}</div>
        </div>
        
        <div class="button-group">
            <c:if test="${facture.statutPaiement != 'PAYEE'}">
                <a href="${pageContext.request.contextPath}/factures/payer/${facture.id}" 
                   class="btn btn-success" onclick="return confirm('Marquer cette facture comme payée?')">Marquer comme payée</a>
            </c:if>
            <a href="${pageContext.request.contextPath}/services/facture/${facture.id}" class="btn btn-primary">
                Ajouter un service
            </a>
            <a href="${pageContext.request.contextPath}/factures" class="btn btn-secondary">Retour</a>
        </div>
    </div>
</body>
</html>