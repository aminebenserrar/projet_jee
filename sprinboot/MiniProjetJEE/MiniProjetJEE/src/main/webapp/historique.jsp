<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Historique des Ventes - EMSI</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body { background-color: #f8f9fa; }
</style>
</head>
<body>
    <div class="container py-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="h3 mb-0">Historique des ventes</h2>
            <a href="articles" class="btn btn-secondary">Retour au stock</a>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-dark">
                            <tr>
                                <th>ID Commande</th>
                                <th>Date de vente</th>
                                <th>Client</th>
                                <th>Articles</th>
                                <th>Quantites</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${commandes}" var="c">
                                <tr>
                                    <td><strong>#${c.id}</strong></td>
                                    <td>${c.dateCommande}</td>
                                    <td><span class="badge text-bg-primary">${c.client}</span></td>
                                    <td>
                                        <c:forEach items="${c.lignes}" var="ligne">
                                            <div>${ligne.nomArticle}</div>
                                        </c:forEach>
                                    </td>
                                    <td>
                                        <c:forEach items="${c.lignes}" var="ligne">
                                            <div><span class="badge text-bg-light border">${ligne.quantite}</span></div>
                                        </c:forEach>
                                    </td>
                                </tr>
                            </c:forEach>

                            <c:if test="${empty commandes}">
                                <tr>
                                    <td colspan="5" class="text-center py-5 text-muted">
                                        Aucune vente n'a ete enregistree pour le moment.
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
