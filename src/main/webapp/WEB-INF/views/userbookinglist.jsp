<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Bookings</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

    <jsp:include page="navbar.jsp" />

    <main class="container mt-5 mb-5">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h2>My Bookings</h2>
                <p class="text-muted">
                    View all your flight bookings.
                </p>
            </div>

            <a href="${pageContext.request.contextPath}/flights/search"
               class="btn btn-primary">
                Search Flights
            </a>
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
                <div class="card shadow-sm">
                    <div class="card-body text-center p-5">
                        <h4>No bookings found</h4>

                        <p class="text-muted">
                            You have not booked any flights yet.
                        </p>

                        <a href="${pageContext.request.contextPath}/flights/search"
                           class="btn btn-primary">
                            Book a Flight
                        </a>
                    </div>
                </div>
            </c:when>

            <c:otherwise>
                <div class="card shadow-sm">
                    <div class="card-body">

                        <div class="table-responsive">
                            <table class="table table-bordered table-hover align-middle">

                                <thead class="table-dark">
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
                                    <c:forEach var="booking" items="${bookings}">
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
                                                ₹ <c:out value="${booking.totalPrice}" />
                                            </td>

                                            <td>
                                                <c:choose>

                                                    <c:when test="${booking.status == 'CONFIRMED'}">
                                                        <span class="badge bg-success">
                                                            Confirmed
                                                        </span>
                                                    </c:when>

                                                    <c:when test="${booking.status == 'CANCELLED'}">
                                                        <span class="badge bg-danger">
                                                            Cancelled
                                                        </span>
                                                    </c:when>

                                                    <c:when test="${booking.status == 'PENDING'}">
                                                        <span class="badge bg-warning text-dark">
                                                            Pending
                                                        </span>
                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">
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

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
    </script>

</body>