<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion du Stock - EMSI</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f7f6; padding: 20px; }
    .user-info {
        text-align: right;
        width: 90%;
        margin: 0 auto 10px auto;
        font-size: 14px;
        color: #555;
    }
    .logout-link {
        color: #dc3545;
        text-decoration: none;
        font-weight: bold;
        margin-left: 10px;
    }
    .logout-link:hover { text-decoration: underline; }
    .alert {
        width: 90%;
        margin: 10px auto;
        padding: 15px;
        border-radius: 5px;
        text-align: center;
        font-weight: bold;
    }
    .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
    .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    h2 { text-align: center; color: #333; margin-bottom: 20px; }
    .top-bar {
        display: flex;
        justify-content: space-between;
        align-items: center;
        width: 90%;
        margin: 0 auto 20px auto;
    }
    .action-buttons { display: flex; gap: 10px; }
    .search-box { display: flex; align-items: center; }
    .search-box input {
        padding: 10px;
        width: 250px;
        border: 1px solid #ccc;
        border-radius: 5px 0 0 5px;
        outline: none;
    }
    .search-box button {
        padding: 10px 20px;
        border: 1px solid #28a745;
        background-color: #28a745;
        color: white;
        border-radius: 0 5px 5px 0;
        cursor: pointer;
        font-weight: bold;
    }
    .btn-reset { margin-left: 10px; text-decoration: none; color: #666; font-size: 13px; }
    .btn-add,
    .btn-history,
    .btn-cart {
        padding: 10px 20px;
        color: white;
        text-decoration: none;
        border-radius: 5px;
        font-weight: bold;
    }
    .btn-add { background-color: #007bff; }
    .btn-history { background-color: #17a2b8; }
    .btn-cart { background-color: #fd7e14; }
    .btn-add:hover { background-color: #0056b3; }
    .btn-history:hover { background-color: #117a8b; }
    .btn-cart:hover { background-color: #dc6a0d; }
    table {
        width: 90%;
        border-collapse: collapse;
        margin: 0 auto;
        background: white;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        border-radius: 8px;
        overflow: hidden;
    }
    th, td { padding: 15px; text-align: left; border-bottom: 1px solid #eee; }
    th { background-color: #343a40; color: white; font-size: 14px; text-transform: uppercase; }
    tr:hover { background-color: #f9f9f9; }
    .action-links a { margin-right: 12px; text-decoration: none; color: #007bff; font-weight: bold; font-size: 13px; }
    .delete-link { color: #dc3545 !important; }
    .order-form { display: flex; align-items: center; margin-top: 10px; border-top: 1px dotted #ccc; padding-top: 10px; }
    .order-form input[type="number"] { width: 60px; padding: 6px; margin-right: 8px; border: 1px solid #ddd; border-radius: 4px; }
    .btn-buy { background-color: #ffc107; border: none; padding: 7px 15px; border-radius: 4px; cursor: pointer; font-weight: bold; color: #212529; transition: 0.2s; }
    .btn-buy:hover { background-color: #e0a800; }
</style>
</head>
<body class="bg-light">

    <div class="user-info">
        Connecte : <span class="client-name">${sessionScope.user}</span>
        <a href="logout" class="logout-link">Deconnexion</a>
    </div>

    <h2>Gestion du Stock d'Articles</h2>

    <c:if test="${param.msg == 'success'}">
        <div class="alert alert-success">Article enregistre avec succes.</div>
    </c:if>
    <c:if test="${param.msg == 'order_success'}">
        <div class="alert alert-success">Commande enregistree et stock mis a jour.</div>
    </c:if>
    <c:if test="${param.msg == 'cart_added'}">
        <div class="alert alert-success">Article ajoute au panier.</div>
    </c:if>
    <c:if test="${param.msg == 'error'}">
        <div class="alert alert-error">Une erreur technique est survenue.</div>
    </c:if>
    <c:if test="${param.msg == 'error_data'}">
        <div class="alert alert-error">Donnees invalides. Verifiez la saisie.</div>
    </c:if>
    <c:if test="${param.msg == 'stock_error'}">
        <div class="alert alert-error">Stock insuffisant pour cette operation.</div>
    </c:if>

    <div class="top-bar">
        <div class="action-buttons">
            <a href="ajouterArticle.jsp" class="btn-add">+ Ajouter Article</a>
            <a href="historique" class="btn-history">Historique Ventes</a>
            <a href="panier" class="btn-cart">Panier (${panierCount})</a>
        </div>

        <div class="search-box">
            <form action="articles" method="get" style="display:flex; align-items:center;">
                <input type="text" name="keyword" placeholder="Rechercher un article..." value="${param.keyword}">
                <button type="submit">Chercher</button>
                <c:if test="${not empty param.keyword}">
                    <a href="articles" class="btn-reset">Effacer</a>
                </c:if>
            </form>
        </div>
    </div>

    <div class="table-responsive">
    <table class="table align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Description</th>
                <th>Prix</th>
                <th>Expiration</th>
                <th>Stock</th>
                <th>Actions & Panier</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listeArticles}" var="art">
                <tr>
                    <td>#${art.id}</td>
                    <td><strong>${art.description}</strong></td>
                    <td>${art.prix} DH</td>
                    <td>${art.date_expiration != null ? art.date_expiration : 'N/A'}</td>
                    <td>
                        <span style="font-weight: bold; color: ${art.quantite_stock <= 5 ? '#dc3545' : '#28a745'}">
                            ${art.quantite_stock}
                        </span>
                        <c:if test="${art.quantite_stock <= 5 && art.quantite_stock > 0}">
                            <br><small style="color:#dc3545;">(Stock faible)</small>
                        </c:if>
                    </td>
                    <td>
                        <div class="action-links">
                            <a href="articles?action=edit&id=${art.id}">Modifier</a>
                            <a href="articles?action=delete&id=${art.id}"
                               class="delete-link"
                               onclick="return confirm('Supprimer cet article definitivement ?')">
                               Supprimer
                            </a>
                        </div>

                        <form action="panier" method="post" class="order-form">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="idArticle" value="${art.id}">
                            <input type="number" name="quantite" value="1" min="1" max="${art.quantite_stock}">
                            <button type="submit" class="btn-buy" ${art.quantite_stock <= 0 ? 'disabled style="background:#ccc; cursor:not-allowed;"' : ''}>
                                ${art.quantite_stock <= 0 ? 'Rupture' : 'Ajouter au panier'}
                            </button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    </div>

</body>
</html>
