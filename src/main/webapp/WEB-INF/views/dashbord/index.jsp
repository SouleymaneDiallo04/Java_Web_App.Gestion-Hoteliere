<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Tableau de Bord - Hôtel Management</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            margin: 20px; 
            background: #f5f5f5;
        }
        .dashboard { 
            max-width: 1200px; 
            margin: 0 auto; 
        }
        .header { 
            background: white; 
            padding: 20px; 
            border-radius: 10px; 
            margin-bottom: 20px; 
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .stats-grid { 
            display: grid; 
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); 
            gap: 20px; 
            margin-bottom: 30px;
        }
        .stat-card { 
            background: white; 
            padding: 20px; 
            border-radius: 10px; 
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .stat-card h3 { 
            margin-top: 0; 
            color: #333; 
            font-size: 1.1em;
        }
        .stat-number { 
            font-size: 2em; 
            font-weight: bold; 
            color: #007bff;
        }
        .stat-desc { 
            color: #666; 
            font-size: 0.9em;
        }
        .recent-activity { 
            background: white; 
            padding: 20px; 
            border-radius: 10px; 
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .activity-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        .menu { 
            margin: 20px 0; 
        }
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
        .percentage {
            font-size: 0.8em;
            color: #28a745;
        }
    </style>
</head>
<body>
    <div class="dashboard">
        <div class="header">
            <h1>📊 Tableau de Bord - Hôtel Management</h1>
            <div class="menu">
                <a href="${pageContext.request.contextPath}/chambres">Chambres</a>
                <a href="${pageContext.request.contextPath}/clients">Clients</a>
                <a href="${pageContext.request.contextPath}/reservations">Réservations</a>
                <a href="${pageContext.request.contextPath}/factures">Factures</a>
                <a href="${pageContext.request.contextPath}/services">Services</a>
            </div>
        </div>
        
        <div class="stats-grid">
            <div class="stat-card">
                <h3>Chambres</h3>
                <div class="stat-number">${stats.totalChambres}</div>
                <div class="stat-desc">
                    ${stats.chambresDisponibles} disponibles<br>
                    ${stats.chambresOccupees} occupées<br>
                    Taux d'occupation: <fmt:formatNumber value="${stats.tauxOccupation}" pattern="0.00"/>%
                </div>
            </div>
            
            <div class="stat-card">
                <h3>Clients</h3>
                <div class="stat-number">${stats.totalClients}</div>
                <div class="stat-desc">Clients enregistrés</div>
            </div>
            
            <div class="stat-card">
                <h3>Réservations</h3>
                <div class="stat-number">${stats.totalReservations}</div>
                <div class="stat-desc">
                    ${stats.reservationsActives} actives<br>
                    <fmt:formatNumber value="${stats.totalReservations == 0 ? 0 : (stats.reservationsActives * 100.0 / stats.totalReservations)}" pattern="0.00"/>% actives
                </div>
            </div>
            
            <div class="stat-card">
                <h3>Factures</h3>
                <div class="stat-number">${stats.totalFactures}</div>
                <div class="stat-desc">
                    ${stats.facturesPayees} payées<br>
                    ${stats.facturesImpayees} impayées<br>
                    Taux de paiement: <fmt:formatNumber value="${stats.tauxPaiement}" pattern="0.00"/>%
                </div>
            </div>
            
            <div class="stat-card">
                <h3>Revenus</h3>
                <div class="stat-number"><fmt:formatNumber value="${stats.revenusTotaux}" pattern="0.00"/> €</div>
                <div class="stat-desc">
                    Dont services: <fmt:formatNumber value="${stats.revenusServices}" pattern="0.00"/> €<br>
                    Impayés: <fmt:formatNumber value="${stats.montantImpaye}" pattern="0.00"/> €
                </div>
            </div>
            
            <div class="stat-card">
                <h3>Revenu moyen</h3>
                <div class="stat-number"><fmt:formatNumber value="${stats.revenuMoyenParChambre}" pattern="0.00"/> €</div>
                <div class="stat-desc">Par chambre occupée</div>
            </div>
        </div>
        
        <div class="recent-activity">
            <h2>Activité récente</h2>
            <div class="activity-grid">
                <div>
                    <h3>Dernières réservations</h3>
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Client</th>
                                <th>Chambre</th>
                                <th>Statut</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="reservation" items="${dernieresReservations}">
                                <tr>
                                    <td>${reservation.id}</td>
                                    <td>${reservation.client.nomComplet}</td>
                                    <td>${reservation.chambre.numero}</td>
                                    <td>${reservation.statut}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                
                <div>
                    <h3>Dernières factures</h3>
                    <table>
                        <thead>
                            <tr>
                                <th>Numéro</th>
                                <th>Client</th>
                                <th>Montant</th>
                                <th>Statut</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="facture" items="${dernieresFactures}">
                                <tr>
                                    <td>${facture.numeroFacture}</td>
                                    <td>${facture.reservation.client.nomComplet}</td>
                                    <td>${facture.montantTotal} €</td>
                                    <td>${facture.statutPaiement}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</body>
</html>