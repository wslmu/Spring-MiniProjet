<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Article List</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Custom styles -->
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
        }
        .navbar-brand {
            font-size: 1.5rem;
            font-weight: bold;
        }
        .table thead th {
            background-color: #0d6efd;
            color: white;
        }
        .btn-action {
            margin-right: 5px;
        }
    </style>
</head>
<body>

    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">Article Manager</a>
            <div class="collapse navbar-collapse justify-content-end">
                <ul class="navbar-nav">
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container mt-5">
        <div class="row justify-content-between align-items-center mb-4">
            <div class="col-md-6">
                <h3>Article List</h3>
            </div>
            <div class="col-md-6 text-end">
                <a href="${pageContext.request.contextPath}/article/add" class="btn btn-primary">Add Article</a>
            </div>
        </div>

        <!-- Messages -->
        <c:if test="${not empty message}">
            <div class="alert alert-success">${message}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <!-- Search Form -->
        <form action="${pageContext.request.contextPath}/search" method="get" class="row g-3 mb-4">
            <div class="col-md-3">
                <label for="searchDescription" class="form-label">Description</label>
                <input type="text" class="form-control" id="searchDescription" name="description" value="${searchDescription}">
            </div>
            <div class="col-md-2">
                <label for="searchMinPrice" class="form-label">Min Price</label>
                <input type="number" step="0.01" class="form-control" id="searchMinPrice" name="minPrice" value="${searchMinPrice}">
            </div>
            <div class="col-md-2">
                <label for="searchMaxPrice" class="form-label">Max Price</label>
                <input type="number" step="0.01" class="form-control" id="searchMaxPrice" name="maxPrice" value="${searchMaxPrice}">
            </div>
            <div class="col-md-2">
                <label for="searchExpiryDate" class="form-label">Expiry Date</label>
                <input type="date" class="form-control" id="searchExpiryDate" name="expiryDate" value="${searchExpiryDate}">
            </div>
            <div class="col-md-2">
                <label for="searchMinStock" class="form-label">Min Stock</label>
                <input type="number" class="form-control" id="searchMinStock" name="minStock" value="${searchMinStock}">
            </div>
            <div class="col-md-1 align-self-end">
                <button type="submit" class="btn btn-primary w-100">Search</button>
            </div>
        </form>

        <!-- Article Table -->
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Description</th>
                    <th>Price</th>
                    <th>Expiry Date</th>
                    <th>Stock Quantity</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="article" items="${articles}">
                    <tr>
                        <td>${article.id}</td>
                        <td>${article.description}</td>
                        <td>${article.price}</td>
                        <td>${article.expiryDate}</td>
                        <td>${article.stockQuantity}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/article/edit?id=${article.id}" class="btn btn-sm btn-warning btn-action">Edit</a>
                            <a href="${pageContext.request.contextPath}/article/delete?id=${article.id}" class="btn btn-sm btn-danger btn-action" onclick="return confirm('Are you sure?')">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <!-- Footer -->
    <footer class="bg-light py-3 mt-5">
        <div class="container text-center">
            <small>&copy; 2023 Article Manager. All rights reserved.</small>
        </div>
    </footer>

    <!-- Bootstrap JS and dependencies -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>

    <!-- JavaScript to hide alerts after 3 seconds -->
    <script>
        window.onload = function () {
            const successMessage = document.querySelector('.alert-success');
            const errorMessage = document.querySelector('.alert-danger');

            if (successMessage) {
                setTimeout(() => {
                    successMessage.style.display = 'none';
                }, 3000);
            }

            if (errorMessage) {
                setTimeout(() => {
                    errorMessage.style.display = 'none';
                }, 3000);
            }
        };
    </script>
</body>
</html>