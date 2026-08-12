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
    <title>My Bookings</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<jsp:include page="navbar.jsp" />

<main class="container mt-5 mb-5">

    <div class="text-center mb-4">
        <h1>My Bookings</h1>

        <p class="text-muted">
            View your flight booking details below.
        </p>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">
            <c:out value="${successMessage}" />
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">
            <c:out value="${errorMessage}" />
        </div>
    </c:if>

    <c:choose>

        <c:when test="${empty bookings}">
            <div class="alert alert-info text-center">
                You do not have any bookings yet.
            </div>
        </c:when>

        <c:otherwise>

            <div class="card shadow-sm">

                <div class="card-header bg-primary text-white">
                    <h5 class="mb-0">Booking History</h5>
                </div>

                <div class="card-body p-0">

                    <div class="table-responsive">

                        <table class="table table-bordered table-hover mb-0">

                            <thead class="table-light">
                            <tr>
                                <th>Booking ID</th>
                                <th>Flight ID</th>
                                <th>Booking Date</th>
                                <th>Journey Date</th>
                                <th>Seats</th>
                                <th>Total Price</th>
                                <th>Status</th>
                            </tr>
                            </thead>

                            <tbody>

                            <c:forEach var="booking"
                                       items="${bookings}">

                                <tr>
                                    <td>
                                        <c:out value="${booking.bookingId}" />
                                    </td>

                                    <td>
                                        <c:out value="${booking.flightId}" />
                                    </td>

                                    <td>
                                        <c:out value="${booking.bookingDate}" />
                                    </td>

                                    <td>
                                        <c:out value="${booking.journeyDate}" />
                                    </td>

                                    <td>
                                        <c:out value="${booking.seats}" />
                                    </td>

                                    <td>
                                        ₹<c:out value="${booking.totalPrice}" />
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${booking.status == 'CONFIRMED'}">
                                                <span class="badge bg-success">
                                                    <c:out value="${booking.status}" />
                                                </span>
                                            </c:when>

                                            <c:when test="${booking.status == 'CANCELLED'}">
                                                <span class="badge bg-danger">
                                                    <c:out value="${booking.status}" />
                                                </span>
                                            </c:when>

                                            <c:otherwise>
                                                <span class="badge bg-warning text-dark">
                                                    <c:out value="${booking.status}" />
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>

                            </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </div>

            </div>

        </c:otherwise>

    </c:choose>

    <div class="mt-4">
        <a href="${pageContext.request.contextPath}/login/userdashboard"
           class="btn btn-secondary">
            Back to Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/flight/search"
           class="btn btn-primary">
            Search Flights
        </a>
    </div>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>