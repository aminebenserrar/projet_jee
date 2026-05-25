<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Historique des Ventes - EMSI</title>
<style>
    body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f8f9fa; padding: 30px; }
    
    /* Titre */
    h2 { text-align: center; color: #2c3e50; margin-bottom: 30px; text-transform: uppercase; letter-spacing: 1px; }

    /* Bouton de retour */
    .btn-back { 
        display: inline-block; 
        margin-bottom: 20px; 
        padding: 10px 20px; 
        background-color: #6c757d; 
        color: white; 
        text-decoration: none; 
        border-radius: 5px; 
        font-weight: bold;
        transition: background 0.3s;
    }
    .btn-back:hover { background-color: #5a6268; }

    /* Tableau */
    table { 
        width: 100%; 
        max-width: 1100px; 
        margin: 0 auto; 
        border-collapse: collapse; 
        background: white; 
        box-shadow: 0 4px 15px rgba(0,0,0,0.1); 
        border-radius: 8px;
        overflow: hidden;
    }
    th, td { padding: 15px; border: 1px solid #eee; text-align: left; }
    th { background-color: #343a40; color: white; font-weight: 600; text-transform: uppercase; font-size: 13px; }
    
    tr:nth-child(even) { background-color: #fcfcfc; }
    tr:hover { background-color: #f1f4f9; }

    /* Badges et style de texte */
    .client-name { color: #007bff; font-weight: bold; }
    .item-name { color: #333; font-weight: 500; }
    .qty-badge { 
        background: #e9ecef; 
        padding: 4px 10px; 
        border-radius: 4px; 
        font-weight: bold; 
        color: #495057; 
        border: 1px solid #ddd;
    }
    .date-text { color: #666; font-size: 14px; }
</style>
</head>
<body>

    <div style="max-width: 1100px; margin: 0 auto;">
        <a href="articles" class="btn-back">← Retour au Stock</a>

        <h2>Historique des Ventes Réalisées</h2>

        <table>
            <thead>
                <tr>
                    <th>ID Commande</th>
                    <th>Date de Vente</th>
                    <th>Client (Login)</th>
                    <th>Article acheté</th>
                    <th>Quantité</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${commandes}" var="c">
                    <tr>
                        <td><strong>#${c.id}</strong></td>
                        
                        <td class="date-text">
                            <%-- Affiche la date formatée --%>
                            ${c.dateCommande}
                        </td>
                        
                        <td class="client-name">
                            ${c.client}
                        </td>
                        
                        <td class="item-name">
                            <%-- Boucle sur les lignes pour afficher le nom de l'article --%>
                            <c:forEach items="${c.lignes}" var="ligne">
                                ${ligne.nomArticle}<br>
                            </c:forEach>
                        </td>
                        
                        <td>
                            <%-- Boucle sur les lignes pour afficher la quantité --%>
                            <c:forEach items="${c.lignes}" var="ligne">
                                <span class="qty-badge">${ligne.quantite}</span><br>
                            </c:forEach>
                        </td>
                    </tr>
                </c:forEach>

                <%-- Message si la liste est vide --%>
                <c:if test="${empty commandes}">
                    <tr>
                        <td colspan="5" style="text-align: center; padding: 40px; color: #999; font-style: italic;">
                            Aucune vente n'a été enregistrée pour le moment.
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>

</body>
</html>