<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier l'Article - EMSI</title>
    <style>
        body { font-family: 'Segoe UI', sans-serif; background-color: #f4f7f6; padding: 50px; }
        .form-container { 
            width: 350px; 
            margin: 0 auto; 
            background: white; 
            padding: 30px; 
            border-radius: 10px; 
            box-shadow: 0 4px 15px rgba(0,0,0,0.1); 
        }
        h2 { text-align: center; color: #2c3e50; margin-top: 0; }
        form { display: flex; flex-direction: column; gap: 15px; }
        input { 
            padding: 12px; 
            border: 1px solid #ddd; 
            border-radius: 5px; 
            outline: none; 
        }
        input:focus { border-color: #007bff; }
        label { font-size: 14px; color: #666; font-weight: bold; }
        .btn-submit { 
            padding: 12px; 
            background-color: #007bff; 
            color: white; 
            border: none; 
            border-radius: 5px; 
            cursor: pointer; 
            font-weight: bold; 
            font-size: 16px;
        }
        .btn-submit:hover { background-color: #0056b3; }
        .btn-cancel { text-align: center; text-decoration: none; color: #666; font-size: 13px; margin-top: 10px; }
    </style>
</head>
<body>

    <div class="form-container">
        <h2>Modifier l'Article #${art.id}</h2>
        <form action="articles" method="post">
            <input type="hidden" name="id" value="${art.id}"> [cite: 78]
            
            <label>Description</label>
            <input type="text" name="description" value="${art.description}" required> [cite: 78]
            
            <label>Prix (DH)</label>
            <input type="number" step="0.01" min="0.01" name="prix" value="${art.prix}" required> [cite: 78, 79]
            
            <label>Quantité en stock</label>
            <input type="number" min="0" name="stock" value="${art.quantite_stock}" required> [cite: 79]
            
            <label>Date d'expiration</label>
            <input type="date" name="expiration" value="${art.date_expiration}"> 
            
            <button type="submit" class="btn-submit">Enregistrer les modifications</button> 
            <a href="articles" class="btn-cancel">Annuler</a> 
        </form>
    </div>

</body>
</html>