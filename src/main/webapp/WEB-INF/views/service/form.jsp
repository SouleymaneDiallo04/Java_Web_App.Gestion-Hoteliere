<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>${empty service.id ? 'Nouveau Service' : 'Éditer Service'}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #333; }
        .form-container { 
            max-width: 600px; 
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
    </style>
</head>
<body>
    <h1>${empty service.id ? 'Nouveau Service' : 'Éditer Service'}</h1>
    
    <div class="form-container">
        <c:if test="${not empty param.error}">
            <div class="error">
                Erreur: ${param.error}
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${empty service.id}">
                <form action="${pageContext.request.contextPath}/services/enregistrer/${facture.id}" method="post">
            </c:when>
            <c:otherwise>
                <form action="${pageContext.request.contextPath}/services/modifier/${service.id}" method="post">
            </c:otherwise>
        </c:choose>
        
            <c:if test="${not empty service.id}">
                <input type="hidden" name="id" value="${service.id}" />
            </c:if>
            
            <div class="form-group">
                <label for="type">Type de service *</label>
                <select id="type" name="type" required>
                    <option value="">Sélectionnez un type</option>
                    <c:forEach var="typeOption" items="${types}">
                        <option value="${typeOption}" ${service.type == typeOption ? 'selected' : ''}>
                            ${typeOption}
                        </option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="3">${service.description}</textarea>
            </div>
            
            <div class="form-group">
                <label for="prix">Prix (€) *</label>
                <input type="number" id="prix" name="prix" 
                       value="${service.prix}" step="0.01" min="0" required />
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-primary">Enregistrer</button>
                <c:choose>
                    <c:when test="${not empty facture}">
                        <a href="${pageContext.request.contextPath}/services/facture/${facture.id}" class="btn-secondary">Annuler</a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/services" class="btn-secondary">Annuler</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </form>
    </div>
</body>
</html>