<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         isELIgnored="false"%>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<jsp:include page="navbar.jsp" />

<main class="container mt-5">

    <div class="card shadow-sm">

        <div class="card-header bg-dark text-white">
            <h2 class="mb-0">Admin Dashboard</h2>
        </div>

        <div class="card-body">

            <h4>
                Welcome,
                <c:out value="${sessionScope.loggedInUser.userName}" />
            </h4>

            <p class="text-muted">
                You are logged in as an administrator.
            </p>

            <div class="row g-3 mt-3">

                <div class="col-md-4">
                    <a href="${pageContext.request.contextPath}/flight/search"
                       class="btn btn-primary w-100">
                        Search Flights
                    </a>
                </div>

                <div class="col-md-4">
                    <a href="${pageContext.request.contextPath}/flight"
                       class="btn btn-success w-100">
                        Manage Flights
                    </a>
                </div>

                <div class="col-md-4">
                    <a href="${pageContext.request.contextPath}/bookings"
                       class="btn btn-warning w-100">
                        Manage Bookings
                    </a>
                </div>

                <div class="col-md-4">
                    <a href="${pageContext.request.contextPath}/users"
                       class="btn btn-info w-100">
                        Manage Users
                    </a>
                </div>

                <div class="col-md-4">
                    <a href="${pageContext.request.contextPath}/login/logout"
                       class="btn btn-danger w-100">
                        Logout
                    </a>
                </div>

            </div>

        </div>

    </div>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>