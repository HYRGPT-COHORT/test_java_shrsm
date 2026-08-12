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
    <title>Book Flight</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<jsp:include page="navbar.jsp" />

<main class="container mt-5 mb-5">

    <h1 class="text-center mb-4">Book Flight</h1>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">
            <c:out value="${errorMessage}" />
        </div>
    </c:if>

    <div class="card shadow-sm mb-4">

        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">Selected Flight</h5>
        </div>

        <div class="card-body">

            <div class="row">

                <div class="col-md-4">
                    <strong>Flight Number</strong>
                    <p><c:out value="${flight.flightNumber}" /></p>
                </div>

                <div class="col-md-4">
                    <strong>Route</strong>
                    <p>
                        <c:out value="${flight.source}" />
                        -
                        <c:out value="${flight.destination}" />
                    </p>
                </div>

                <div class="col-md-4">
                    <strong>Price Per Seat</strong>
                    <p>
                        ₹<c:out value="${flight.pricePerSeat}" />
                    </p>
                </div>

                <div class="col-md-4">
                    <strong>Departure Time</strong>
                    <p>
                        <c:out value="${flight.departureTime}" />
                    </p>
                </div>

                <div class="col-md-4">
                    <strong>Arrival Time</strong>
                    <p>
                        <c:out value="${flight.arrivalTime}" />
                    </p>
                </div>

                <div class="col-md-4">
                    <strong>Available Capacity</strong>
                    <p>
                        <c:out value="${flight.capacity}" />
                    </p>
                </div>

            </div>

        </div>
    </div>

    <div class="card shadow-sm">

        <div class="card-header bg-dark text-white">
            <h5 class="mb-0">Booking Details</h5>
        </div>

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/bookings/create"
                  method="post">

                <input type="hidden"
                       name="flightId"
                       value="${flight.flightId}">

                <div class="mb-3">

                    <label for="journeyDate"
                           class="form-label">
                        Journey Date
                    </label>

                    <input type="date"
                           id="journeyDate"
                           name="journeyDate"
                           class="form-control"
                           min="${today}"
                           required>
                </div>

                <div class="mb-3">

                    <label for="seats"
                           class="form-label">
                        Number of Seats
                    </label>

                    <input type="number"
                           id="seats"
                           name="seats"
                           class="form-control"
                           min="1"
                           max="${flight.capacity}"
                           required>
                </div>

                <button type="submit"
                        class="btn btn-success">
                    Confirm Booking
                </button>

                <a href="${pageContext.request.contextPath}/flight/search"
                   class="btn btn-secondary">
                    Back to Search
                </a>

            </form>

        </div>
    </div>

</main>

</body>
</html>

