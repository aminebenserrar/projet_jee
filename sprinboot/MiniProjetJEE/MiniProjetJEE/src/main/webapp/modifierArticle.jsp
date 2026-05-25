<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier l'Article - EMSI</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-md-7 col-lg-5">
                <div class="card shadow-sm border-0">
                    <div class="card-body p-4">
                        <h2 class="h4 text-center mb-4">Modifier l'Article #${art.id}</h2>

                        <form action="articles" method="post">
                            <input type="hidden" name="id" value="${art.id}">

                            <div class="mb-3">
                                <label class="form-label">Description</label>
                                <input type="text" name="description" value="${art.description}" class="form-control" required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Prix (DH)</label>
                                <input type="number" step="0.01" min="0.01" name="prix" value="${art.prix}" class="form-control" required>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Quantite en stock</label>
                                <input type="number" min="0" name="stock" value="${art.quantite_stock}" class="form-control" required>
                            </div>

                            <div class="mb-4">
                                <label class="form-label">Date d'expiration</label>
                                <input type="date" name="expiration" value="${art.date_expiration}" class="form-control">
                            </div>

                            <div class="d-flex gap-2">
                                <button type="submit" class="btn btn-primary flex-fill">Enregistrer les modifications</button>
                                <a href="articles" class="btn btn-outline-secondary flex-fill">Annuler</a>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
