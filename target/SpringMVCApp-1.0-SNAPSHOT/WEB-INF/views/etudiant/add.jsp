<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />
<jsp:include page="/WEB-INF/views/layout/navbar.jsp" />

<div class="container">

    <h3 class="mb-3">
        <c:choose>
            <c:when test="${model.etudiant != null}">Modifier un Étudiant</c:when>
            <c:otherwise>Ajouter un Étudiant</c:otherwise>
        </c:choose>
    </h3>

    <!-- ✔ FORMULAIRE /etudiants/save -->
    <form method="post" action="${pageContext.request.contextPath}/etudiants/save">

        <!-- ✔ ID caché si édition -->
        <c:if test="${model.etudiant != null}">
            <input type="hidden" name="id" value="${model.etudiant.id}" />
        </c:if>

        <div class="mb-3">
            <label class="form-label">Nom</label>
            <input class="form-control"
                   name="nom"
                   value="${model.etudiant.nom}"
                   required />
        </div>

        <div class="mb-3">
            <label class="form-label">Prénom</label>
            <input class="form-control"
                   name="prenom"
                   value="${model.etudiant.prenom}"
                   required />
        </div>

        <div class="mb-3">
            <label class="form-label">Filière</label>
            <select class="form-select" name="filiere" required>

                <c:forEach var="f" items="${model.filieres}">
                    <option value="${f.id}"
                        <c:if test="${model.etudiant != null && f.id == model.etudiant.filiere.id}">
                            selected
                        </c:if>>
                        ${f.nom}
                    </option>
                </c:forEach>

            </select>
        </div>

        <button class="btn btn-success">
            <c:choose>
                <c:when test="${model.etudiant != null}">Mettre à jour</c:when>
                <c:otherwise>Enregistrer</c:otherwise>
            </c:choose>
        </button>

        <!-- ✔ Retour correct -->
        <a href="${pageContext.request.contextPath}/etudiants"
           class="btn btn-secondary">Annuler</a>

    </form>

</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />
