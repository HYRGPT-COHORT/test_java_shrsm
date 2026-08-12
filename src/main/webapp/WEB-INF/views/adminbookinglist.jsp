<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Booking List</title>

    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
        rel="stylesheet">
</head>

<body class="bg-light">

    <!-- Include common navigation bar -->
    <jsp:include page="navbar.jsp" />

    <main class="container mt-5">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2 class="text-primary">All Bookings</h2>

            <a href="${pageContext.request.contextPath}/login/admin-dashboard"
               class="btn btn-secondary">
                Back to Dashboard
            </a>
        </div>

        <!-- Success message -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">
                ${successMessage}
            </div>
        </c:if>

        <!-- Error message -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">
                ${errorMessage}
            </div>
        </c:if>

        <div class="card shadow">

            <div class="card-header bg-primary text-white">
                <h5 class="mb-0">Booking Details</h5>
            </div>

            <div class="card-body">

                <c:choose>

                    <c:when test="${not empty bookings}">

                        <div class="table-responsive">
                            <table class="table table-bordered table-striped table-hover align-middle">

                                <thead class="table-dark">
                                    <tr>
                                        <th>Booking ID</th>
                                        <th>Booking Date</th>
                                        <th>Journey Date</th>
                                        <th>Seats</th>
                                        <th>Total Price</th>
                                        <th>Status</th>
                                        <th>Flight ID</th>
                                        <th>User ID</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    <c:forEach var="booking" items="${bookings}">
                                        <tr>
                                            <td>${booking.bookingId}</td>
                                            <td>${booking.bookingDate}</td>
                                            <td>${booking.journeyDate}</td>
                                            <td>${booking.seats}</td>
                                            <td>
                                                ₹ ${booking.totalPrice}
                                            </td>
                                            <td>
                                                <c:choose>
                                                    <c:when test="${booking.status eq 'CONFIRMED'}">
                                                        <span class="badge bg-success">
                                                            ${booking.status}
                                                        </span>
                                                    </c:when>

                                                    <c:when test="${booking.status eq 'CANCELLED'}">
                                                        <span class="badge bg-danger">
                                                            ${booking.status}
                                                        </span>
                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="badge bg-warning text-dark">
                                                            ${booking.status}
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            <td>${booking.flightId}</td>
                                            <td>${booking.userId}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>

                            </table>
                        </div>

                    </c:when>

                    <c:otherwise>
                        <div class="alert alert-info text-center mb-0">
                            No bookings found.
                        </div>
                    </c:otherwise>

                </c:choose>

            </div>
        </div>

    </main>

    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>