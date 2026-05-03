<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Gestion des Factures</title>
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
        .details { background: #17a2b8; color: white; }
        .payer { background: #28a745; color: white; }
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
        .status-payee { color: green; font-weight: bold; }
        .status-impayee { color: red; font-weight: bold; }
        .status-partielle { color: orange; font-weight: bold; }
    </style>
</head>
<body>
    <h1>💰 Gestion des Factures</h1>
    
    <div class="menu">
        <a href="${pageContext.request.contextPath}/">Accueil</a>
        <a href="${pageContext.request.contextPath}/factures">Toutes les factures</a>
        <a href="${pageContext.request.contextPath}/factures/payees">Factures payées</a>
        <a href="${pageContext.request.contextPath}/factures/impayees">Factures impayées</a>
    </div>
    
    <div class="stats">
        <h3>Statistiques</h3>
        <p>Total: ${total} factures | Payées: ${payees} | Impayées: ${impayees}</p>
        <p>Revenus totaux: ${totalRevenus} € | Montant impayé: ${montantImpaye} €</p>
    </div>
    
    <div class="search-form">
        <h3>Rechercher des factures</h3>
        <form method="get" action="${pageContext.request.contextPath}/factures/rechercher">
            <input type="text" name="numeroFacture" placeholder="Numéro de facture">
            <select name="statut">
                <option value="">Tous les statuts</option>
                <option value="PAYEE">Payée</option>
                <option value="IMPAYEE">Impayée</option>
                <option value="PARTIELLE">Partielle</option>
            </select>
            <button type="submit">Rechercher</button>
        </form>
    </div>
    
    <h2>Liste des Factures</h2>
    
    <table>
        <thead>
            <tr>
                <th>Numéro</th>
                <th>Date</th>
                <th>Client</th>
                <th>Chambre</th>
                <th>Montant total</th>
                <th>Statut</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="facture" items="${factures}">
                <tr>
                    <td>${facture.numeroFacture}</td>
                    <td><fmt:formatDate value="${facture.dateFacture}" pattern="dd/MM/yyyy" /></td>
                    <td>${facture.reservation.client.nomComplet}</td>
                    <td>${facture.reservation.chambre.numero}</td>
                    <td>${facture.montantTotal} €</td>
                    <td class="status-${facture.statutPaiement.toLowerCase()}">${facture.statutPaiement}</td>
                    <td class="actions">
                        <a class="details" href="${pageContext.request.contextPath}/factures/details/${facture.id}">Détails</a>
                        <c:if test="${facture.statutPaiement != 'PAYEE'}">
                            <a class="payer" href="${pageContext.request.contextPath}/factures/payer/${facture.id}" 
                               onclick="return confirm('Marquer cette facture comme payée?')">Payer</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <c:if test="${empty factures}">
        <p style="text-align: center; margin-top: 20px; color: #666;">
            Aucune facture trouvée.
        </p>
    </c:if>
</body>
</html>