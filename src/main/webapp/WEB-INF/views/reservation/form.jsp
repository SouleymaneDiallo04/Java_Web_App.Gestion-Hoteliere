<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>${empty reservation.id ? 'Nouvelle Réservation' : 'Éditer Réservation'}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .form-container { 
            max-width: 800px; 
            margin: 20px auto; 
            padding: 20px; 
            border: 1px solid #ddd; 
            border-radius: 5px; 
            background: #f9f9f9; 
        }
        .form-group { margin-bottom: 15px; }
        label { 
            display: block; 
            margin-bottom: 5px; 
            font-weight: bold; 
        }
        input[type="text"], 
        input[type="number"],
        input[type="date"],
        select,
        textarea { 
            width: 100%; 
            padding: 8px; 
            border: 1px solid #ddd; 
            border-radius: 4px; 
            box-sizing: border-box; 
        }
        .button-group { 
            margin-top: 20px; 
            text-align: center; 
        }
        button, .btn { 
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
        .error { 
            color: red; 
            background: #ffe6e6; 
            padding: 10px; 
            border-radius: 4px; 
            margin-bottom: 15px; 
        }
        .two-columns {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
    </style>
</head>
<body>
    <h1>${empty reservation.id ? 'Nouvelle Réservation' : 'Éditer Réservation'}</h1>
    
    <div class="form-container">
        <c:if test="${not empty param.error}">
            <div class="error">
                Erreur: ${param.error}
            </div>
        </c:if>
        
        <form action="${pageContext.request.contextPath}/reservations/enregistrer" method="post">
            <c:if test="${not empty reservation.id}">
                <input type="hidden" name="id" value="${reservation.id}" />
            </c:if>
            
            <div class="two-columns">
                <div class="form-group">
                    <label for="clientId">Client *</label>
                    <select id="clientId" name="clientId" required>
                        <option value="">Sélectionnez un client</option>
                        <c:forEach var="client" items="${clients}">
                            <option value="${client.id}" ${reservation.client.id == client.id ? 'selected' : ''}>
                                ${client.nom} ${client.prenom} (${client.email})
                            </option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="chambreId">Chambre *</label>
                    <select id="chambreId" name="chambreId" required>
                        <option value="">Sélectionnez une chambre</option>
                        <c:forEach var="chambre" items="${chambres}">
                            <option value="${chambre.id}" ${reservation.chambre.id == chambre.id ? 'selected' : ''}>
                                ${chambre.numero} (${chambre.type}) - ${chambre.prixParNuit}€/nuit
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>
            
            <div class="two-columns">
                <div class="form-group">
                    <label for="dateArrivee">Date d'arrivée *</label>
                    <input type="date" id="dateArrivee" name="dateArrivee" 
                           value="${reservation.dateArrivee}" required />
                </div>
                
                <div class="form-group">
                    <label for="dateDepart">Date de départ *</label>
                    <input type="date" id="dateDepart" name="dateDepart" 
                           value="${reservation.dateDepart}" required />
                </div>
            </div>
            
            <div class="form-group">
                <label for="nombrePersonnes">Nombre de personnes</label>
                <input type="number" id="nombrePersonnes" name="nombrePersonnes" 
                       value="${reservation.nombrePersonnes}" min="1" />
            </div>
            
            <c:if test="${not empty reservation.id}">
                <div class="form-group">
                    <label for="statut">Statut</label>
                    <select id="statut" name="statut">
                        <c:forEach var="statutOption" items="${statuts}">
                            <option value="${statutOption}" ${reservation.statut == statutOption ? 'selected' : ''}>
                                ${statutOption}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </c:if>
            
            <div class="form-group">
                <label for="observations">Observations</label>
                <textarea id="observations" name="observations" rows="3">${reservation.observations}</textarea>
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-primary">Enregistrer</button>
                <a href="${pageContext.request.contextPath}/reservations" class="btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</body>
</html>