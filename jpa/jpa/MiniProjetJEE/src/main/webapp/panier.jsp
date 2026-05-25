<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Panier - EMSI</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f7f6; padding: 20px; }
    .wrapper { width: 92%; max-width: 1100px; margin: 0 auto; }
    .user-info { text-align: right; margin-bottom: 10px; font-size: 14px; color: #555; }
    .logout-link { color: #dc3545; text-decoration: none; font-weight: bold; margin-left: 10px; }
    .logout-link:hover { text-decoration: underline; }
    h2 { text-align: center; color: #333; margin-bottom: 20px; }
    .top-bar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
    .btn-back, .btn-clear, .btn-order, .btn-update, .btn-remove {
        border: none;
        border-radius: 5px;
        padding: 10px 16px;
        color: white;
        text-decoration: none;
        font-weight: bold;
        cursor: pointer;
    }
    .btn-back { background-color: #6c757d; }
    .btn-clear { background-color: #dc3545; }
    .btn-order { background-color: #28a745; }
    .btn-update { background-color: #007bff; padding: 8px 12px; }
    .btn-remove { background-color: #fd7e14; padding: 8px 12px; }
    .summary { display: flex; gap: 15px; margin-bottom: 20px; }
    .summary-card {
        background: white;
        padding: 15px 20px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        min-width: 180px;
    }
    .summary-card strong { display: block; color: #666; margin-bottom: 8px; font-size: 13px; text-transform: uppercase; }
    .summary-card span { font-size: 22px; color: #222; font-weight: bold; }
    .alert {
        margin: 10px 0 20px 0;
        padding: 15px;
        border-radius: 5px;
        text-align: center;
        font-weight: bold;
    }
    .alert-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
    .alert-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); border-radius: 8px; overflow: hidden; }
    th, td { padding: 15px; text-align: left; border-bottom: 1px solid #eee; }
    th { background-color: #343a40; color: white; font-size: 14px; text-transform: uppercase; }
    tr:hover { background-color: #f9f9f9; }
    .qty-input { width: 70px; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
    .inline-form { display: inline-flex; align-items: center; gap: 8px; margin-right: 8px; }
    .empty-state {
        background: white;
        padding: 40px;
        border-radius: 8px;
        text-align: center;
        box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        color: #666;
    }
    .footer-actions { display: flex; justify-content: space-between; align-items: center; margin-top: 20px; }
</style>
</head>
<body class="bg-light">
    <div class="wrapper">
        <div class="user-info">
            Connecte : <span>${sessionScope.user}</span>
            <a href="logout" class="logout-link">Deconnexion</a>
        </div>

        <h2>Panier</h2>

        <div class="top-bar">
            <a href="articles" class="btn-back">Retour aux articles</a>
        </div>

        <c:if test="${param.msg == 'updated'}">
            <div class="alert alert-success">Panier mis a jour.</div>
        </c:if>
        <c:if test="${param.msg == 'removed'}">
            <div class="alert alert-success">Article retire du panier.</div>
        </c:if>
        <c:if test="${param.msg == 'cleared'}">
            <div class="alert alert-success">Panier vide.</div>
        </c:if>
        <c:if test="${param.msg == 'empty'}">
            <div class="alert alert-error">Le panier est vide.</div>
        </c:if>
        <c:if test="${param.msg == 'stock_error'}">
            <div class="alert alert-error">Le stock a change. Verifiez votre panier.</div>
        </c:if>
        <c:if test="${param.msg == 'error'}">
            <div class="alert alert-error">Une erreur technique est survenue.</div>
        </c:if>
        <c:if test="${param.msg == 'error_data'}">
            <div class="alert alert-error">Quantite invalide.</div>
        </c:if>

        <div class="summary">
            <div class="summary-card">
                <strong>Articles</strong>
                <span>${panierCount}</span>
            </div>
            <div class="summary-card">
                <strong>Total</strong>
                <span>${panierTotal} DH</span>
            </div>
        </div>

        <c:choose>
            <c:when test="${empty panierItems}">
                <div class="empty-state">
                    Aucun article dans le panier.
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Article</th>
                            <th>Prix unitaire</th>
                            <th>Quantite</th>
                            <th>Sous-total</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${panierItems}" var="ligne">
                            <tr>
                                <td><strong>${ligne.nomArticle}</strong></td>
                                <td>${ligne.prixUnitaire} DH</td>
                                <td>
                                    <form action="panier" method="post" class="inline-form">
                                        <input type="hidden" name="action" value="update">
                                        <input type="hidden" name="idArticle" value="${ligne.idArticle}">
                                        <input type="number" name="quantite" value="${ligne.quantite}" min="0" class="qty-input">
                                        <button type="submit" class="btn-update">Mettre a jour</button>
                                    </form>
                                </td>
                                <td>${ligne.prixUnitaire * ligne.quantite} DH</td>
                                <td>
                                    <form action="panier" method="post" class="inline-form">
                                        <input type="hidden" name="action" value="remove">
                                        <input type="hidden" name="idArticle" value="${ligne.idArticle}">
                                        <button type="submit" class="btn-remove">Retirer</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <div class="footer-actions">
                    <form action="panier" method="post">
                        <input type="hidden" name="action" value="clear">
                        <button type="submit" class="btn-clear">Vider le panier</button>
                    </form>

                    <form action="commander" method="post">
                        <button type="submit" class="btn-order">Valider la commande</button>
                    </form>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
