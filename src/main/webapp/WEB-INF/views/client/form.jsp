<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>${empty client.id ? 'Nouveau Client' : 'Éditer Client'}</title>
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
        input[type="email"] { 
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
    <h1>${empty client.id ? 'Nouveau Client' : 'Éditer Client'}</h1>
    
    <div class="form-container">
        <c:if test="${not empty param.error}">
            <div class="error">
                Erreur: ${param.error}
            </div>
        </c:if>
        
        <form action="${pageContext.request.contextPath}/clients/enregistrer" method="post">
            <c:if test="${not empty client.id}">
                <input type="hidden" name="id" value="${client.id}" />
            </c:if>
            
            <div class="form-group">
                <label for="nom">Nom *</label>
                <input type="text" id="nom" name="nom" value="${client.nom}" required />
            </div>
            
            <div class="form-group">
                <label for="prenom">Prénom *</label>
                <input type="text" id="prenom" name="prenom" value="${client.prenom}" required />
            </div>
            
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" value="${client.email}" />
            </div>
            
            <div class="form-group">
                <label for="telephone">Téléphone</label>
                <input type="text" id="telephone" name="telephone" value="${client.telephone}" />
            </div>
            
            <div class="form-group">
                <label for="adresse">Adresse</label>
                <input type="text" id="adresse" name="adresse" value="${client.adresse}" />
            </div>
            
            <div class="form-group">
                <label for="cin">CIN</label>
                <input type="text" id="cin" name="cin" value="${client.cin}" />
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-primary">Enregistrer</button>
                <a href="${pageContext.request.contextPath}/clients" class="btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</body>
</html>