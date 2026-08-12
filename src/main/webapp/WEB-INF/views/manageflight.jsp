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
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Manage Flights</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<jsp:include page="navbar.jsp" />

<main class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h1 class="fw-bold">Manage Flights</h1>
            <p class="text-muted mb-0">
                Create, update, view, and delete flights.
            </p>
        </div>

        <a href="${pageContext.request.contextPath}/flight/search"
           class="btn btn-outline-primary">
            Search Flights
        </a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success alert-dismissible fade show"
             role="alert">

            <c:out value="${successMessage}" />

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Close">
            </button>
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show"
             role="alert">

            <c:out value="${errorMessage}" />

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Close">
            </button>
        </div>
    </c:if>

    <div class="card shadow-sm mb-4">

        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">
                <c:choose>
                    <c:when test="${flight.flightId > 0}">
                        Edit Flight
                    </c:when>
                    <c:otherwise>
                        Add New Flight
                    </c:otherwise>
                </c:choose>
            </h5>
        </div>

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/flight/save"
                  method="post">

                <input type="hidden"
                       name="flightId"
                       value="${flight.flightId}">

                <div class="row g-3">

                    <div class="col-md-4">
                        <label for="flightNumber"
                               class="form-label">
                            Flight Number
                        </label>

                        <input type="text"
                               id="flightNumber"
                               name="flightNumber"
                               class="form-control"
                               value="${flight.flightNumber}"
                               maxlength="50"
                               required>
                    </div>

                    <div class="col-md-4">
                        <label for="source"
                               class="form-label">
                            Source
                        </label>

                        <input type="text"
                               id="source"
                               name="source"
                               class="form-control"
                               value="${flight.source}"
                               maxlength="50"
                               required>
                    </div>

                    <div class="col-md-4">
                        <label for="destination"
                               class="form-label">
                            Destination
                        </label>

                        <input type="text"
                               id="destination"
                               name="destination"
                               class="form-control"
                               value="${flight.destination}"
                               maxlength="50"
                               required>
                    </div>

                    <div class="col-md-3">
                        <label for="departureTime"
                               class="form-label">
                            Departure Time
                        </label>

                        <input type="text"
                               id="departureTime"
                               name="departureTime"
                               class="form-control"
                               placeholder="10:30 AM"
                               value="${flight.departureTime}"
                               maxlength="50"
                               required>
                    </div>

                    <div class="col-md-3">
                        <label for="arrivalTime"
                               class="form-label">
                            Arrival Time
                        </label>

                        <input type="text"
                               id="arrivalTime"
                               name="arrivalTime"
                               class="form-control"
                               placeholder="1:30 PM"
                               value="${flight.arrivalTime}"
                               maxlength="50"
                               required>
                    </div>

                    <div class="col-md-3">
                        <label for="capacity"
                               class="form-label">
                            Capacity
                        </label>

                        <input type="number"
                               id="capacity"
                               name="capacity"
                               class="form-control"
                               value="${flight.capacity}"
                               min="1"
                               required>
                    </div>

                    <div class="col-md-3">
                        <label for="pricePerSeat"
                               class="form-label">
                            Price Per Seat
                        </label>

                        <input type="number"
                               id="pricePerSeat"
                               name="pricePerSeat"
                               class="form-control"
                               value="${flight.pricePerSeat}"
                               min="0.01"
                               step="0.01"
                               required>
                    </div>

                </div>

                <div class="mt-4">

                    <button type="submit"
                            class="btn btn-success">

                        <c:choose>
                            <c:when test="${flight.flightId > 0}">
                                Update Flight
                            </c:when>
                            <c:otherwise>
                                Create Flight
                            </c:otherwise>
                        </c:choose>
                    </button>

                    <a href="${pageContext.request.contextPath}/flight/manage"
                       class="btn btn-secondary ms-2">
                        Clear
                    </a>

                </div>

            </form>

        </div>
    </div>

    <div class="card shadow-sm">

        <div class="card-header bg-dark text-white">
            <h5 class="mb-0">All Flights</h5>
        </div>

        <div class="table-responsive">

            <table class="table table-bordered table-hover
                          align-middle text-center mb-0">

                <thead class="table-light">
                <tr>
                    <th>ID</th>
                    <th>Flight Number</th>
                    <th>Source</th>
                    <th>Destination</th>
                    <th>Departure</th>
                    <th>Arrival</th>
                    <th>Capacity</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
                </thead>

                <tbody>

                <c:choose>

                    <c:when test="${not empty flights}">

                        <c:forEach var="flight"
                                   items="${flights}">

                            <tr>
                                <td>
                                    <c:out value="${flight.flightId}" />
                                </td>

                                <td>
                                    <c:out value="${flight.flightNumber}" />
                                </td>

                                <td>
                                    <c:out value="${flight.source}" />
                                </td>

                                <td>
                                    <c:out value="${flight.destination}" />
                                </td>

                                <td>
                                    <c:out value="${flight.departureTime}" />
                                </td>

                                <td>
                                    <c:out value="${flight.arrivalTime}" />
                                </td>

                                <td>
                                    <c:out value="${flight.capacity}" />
                                </td>

                                <td>
                                    ₹<c:out value="${flight.pricePerSeat}" />
                                </td>

                                <td>
                                    <a href="${pageContext.request.contextPath}/flight/edit/${flight.flightId}"
                                       class="btn btn-warning btn-sm">
                                        Edit
                                    </a>

                                    <form action="${pageContext.request.contextPath}/flight/delete/${flight.flightId}"
                                          method="post"
                                          class="d-inline">

                                        <button type="submit"
                                                class="btn btn-danger btn-sm">
                                            Delete
                                        </button>

                                    </form>
                                </td>
                            </tr>

                        </c:forEach>

                    </c:when>

                    <c:otherwise>
                        <tr>
                            <td colspan="9"
                                class="text-center text-muted">
                                No flights available.
                            </td>
                        </tr>
                    </c:otherwise>

                </c:choose>

                </tbody>

            </table>

        </div>
    </div>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>