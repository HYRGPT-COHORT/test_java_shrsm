<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    isELIgnored="false"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Flight</title>

    <link
        rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

    <jsp:include page="navbar.jsp" />

    <main class="container mt-5 mb-5">

        <div class="text-center mb-4">
            <h1>Flight Details</h1>
            <p class="text-muted">
                View complete information about this flight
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

            <c:when test="${not empty flight}">

                <div class="row justify-content-center">
                    <div class="col-md-8">

                        <div class="card shadow">

                            <div class="card-header bg-primary text-white">
                                <h4 class="mb-0">
                                    Flight
                                    <c:out value="${flight.flightNumber}" />
                                </h4>
                            </div>

                            <div class="card-body">

                                <table class="table table-bordered">

                                    <tr>
                                        <th>Flight ID</th>
                                        <td>
                                            <c:out value="${flight.flightId}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Flight Number</th>
                                        <td>
                                            <c:out value="${flight.flightNumber}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Source</th>
                                        <td>
                                            <c:out value="${flight.source}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Destination</th>
                                        <td>
                                            <c:out value="${flight.destination}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Departure Time</th>
                                        <td>
                                            <c:out value="${flight.departureTime}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Arrival Time</th>
                                        <td>
                                            <c:out value="${flight.arrivalTime}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Total Capacity</th>
                                        <td>
                                            <c:out value="${flight.capacity}" />
                                        </td>
                                    </tr>

                                    <tr>
                                        <th>Price Per Seat</th>
                                        <td>
                                            ₹ <c:out value="${flight.pricePerSeat}" />
                                        </td>
                                    </tr>

                                </table>

                                <div class="d-flex justify-content-between mt-4">

                                    <a
                                        href="${pageContext.request.contextPath}/flights/search"
                                        class="btn btn-secondary">
                                        Back to Search
                                    </a>

                                    <c:choose>

                                        <c:when test="${sessionScope.userRole eq 'ADMIN'}">

                                            <a
                                                href="${pageContext.request.contextPath}/flights"
                                                class="btn btn-primary">
                                                Manage Flights
                                            </a>

                                        </c:when>

                                        <c:when test="${not empty sessionScope.loggedInUser}">

                                            <a
                                                href="${pageContext.request.contextPath}/bookings/new?flightId=${flight.flightId}"
                                                class="btn btn-success">
                                                Book Now
                                            </a>

                                        </c:when>

                                        <c:otherwise>

                                            <a
                                                href="${pageContext.request.contextPath}/login?role=USER"
                                                class="btn btn-success">
                                                Login to Book
                                            </a>

                                        </c:otherwise>

                                    </c:choose>

                                </div>

                            </div>

                        </div>

                    </div>
                </div>

            </c:when>

            <c:otherwise>

                <div class="alert alert-warning text-center">
                    Flight details are not available.
                </div>

                <div class="text-center">
                    <a
                        href="${pageContext.request.contextPath}/flights/search"
                        class="btn btn-primary">
                        Search Flights
                    </a>
                </div>

            </c:otherwise>

        </c:choose>

    </main>

    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>