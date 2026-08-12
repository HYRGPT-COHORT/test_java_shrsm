<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <title>Airplane Ticket Booking</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
        rel="stylesheet">
</head>

<body class="bg-light">

    <nav class="navbar navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand"
               href="${pageContext.request.contextPath}/home">
                Airplane Ticket Booking
            </a>

            <div>
                <a class="btn btn-light btn-sm me-2"
                   href="${pageContext.request.contextPath}/flight/search">
                    Search Flights
                </a>
            </div>
        </div>
    </nav>

    <main class="container mt-5">

        <div class="text-center mb-5">
            <h1>Airplane Ticket Booking System</h1>

            <p class="text-muted">
                Please select your role to continue
            </p>
        </div>

        <div class="row justify-content-center g-4">

            <!-- Admin Login -->
            <div class="col-md-4">
                <div class="card shadow text-center h-100">
                    <div class="card-body">

                        <h4 class="card-title">Administrator</h4>

                        <p class="card-text">
                            Manage flights, bookings and users.
                        </p>

                        <a href="${pageContext.request.contextPath}/login?role=ADMIN"
                           class="btn btn-primary">
                            Admin Login
                        </a>

                    </div>
                </div>
            </div>

            <!-- User Login -->
            <div class="col-md-4">
                <div class="card shadow text-center h-100">
                    <div class="card-body">

                        <h4 class="card-title">User</h4>

                        <p class="card-text">
                            Search flights and book airline tickets.
                        </p>

                        <a href="${pageContext.request.contextPath}/login?role=USER"
                           class="btn btn-success">
                            User Login
                        </a>

                    </div>
                </div>
            </div>

        </div>

        <div class="row justify-content-center mt-4 g-3">

            <div class="col-md-3">
                <a href="${pageContext.request.contextPath}/flight/search"
                   class="btn btn-outline-primary w-100">
                    Search Flights
                </a>
            </div>

            <div class="col-md-3">
                <a href="${pageContext.request.contextPath}/users/register"
                   class="btn btn-outline-success w-100">
                    Create Account
                </a>
            </div>

        </div>

    </main>

</body>
</html>

