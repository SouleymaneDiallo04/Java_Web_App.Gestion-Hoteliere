<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<jsp:include page="/WEB-INF/views/layout/header.jsp" />
<jsp:include page="/WEB-INF/views/layout/navbar.jsp" />

<div class="container mt-4">

    <div class="alert alert-primary text-center fw-bold">
        Bienvenue dans le Système de Gestion Académique
    </div>

    <div class="row mt-4">

        <!-- Filières -->
        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Filières</h5>
                    <p class="card-text">Gérer les filières d’enseignement.</p>

                    <a href="${pageContext.request.contextPath}/filiere/list"
                       class="btn btn-primary">Accéder</a>
                </div>
            </div>
        </div>

        <!-- Modules -->
        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Modules</h5>
                    <p class="card-text">Gérer les modules associés aux filières.</p>

                    <a href="${pageContext.request.contextPath}/module/list"
                       class="btn btn-primary">Accéder</a>
                </div>
            </div>
        </div>

        <!-- Étudiants -->
        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Étudiants</h5>
                    <p class="card-text">Gérer les informations des étudiants.</p>

                    <a href="${pageContext.request.contextPath}/etudiants"
                       class="btn btn-primary">Accéder</a>
                </div>
            </div>
        </div>

        <!-- Notes -->
        <div class="col-md-3">
            <div class="card shadow-sm">
                <div class="card-body text-center">
                    <h5 class="card-title">Notes</h5>
                    <p class="card-text">Attribuer les notes aux étudiants.</p>

                    <a href="${pageContext.request.contextPath}/note"
                       class="btn btn-primary">Accéder</a>
                </div>
            </div>
        </div>

    </div>

</div>

<jsp:include page="/WEB-INF/views/layout/footer.jsp" />
