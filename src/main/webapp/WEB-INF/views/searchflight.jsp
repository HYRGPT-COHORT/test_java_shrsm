<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         isELIgnored="false" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<%@ taglib prefix="fn"
           uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Search Flights</title>

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<jsp:include page="navbar.jsp" />

<main class="container py-5">

    <div class="text-center mb-4">
        <h1 class="fw-bold">Search Flights</h1>
        <p class="text-muted mb-0">
            Find available flights by source and destination.
        </p>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <c:out value="${successMessage}" />

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Close">
            </button>
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <c:out value="${errorMessage}" />

            <button type="button"
                    class="btn-close"
                    data-bs-dismiss="alert"
                    aria-label="Close">
            </button>
        </div>
    </c:if>

    <div class="card shadow-sm border-0 mb-4">

        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">Flight Search</h5>
        </div>

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/flight/search"
                  method="post">

                <div class="row g-3 align-items-end">

                    <div class="col-12 col-md-5">

                        <label for="source"
                               class="form-label fw-semibold">
                            Source
                        </label>

                        <input type="text"
                               id="source"
                               name="source"
                               class="form-control"
                               placeholder="Enter departure city"
                               value="${fn:escapeXml(searchRequest.source)}"
                               required>
                    </div>

                    <div class="col-12 col-md-5">

                        <label for="destination"
                               class="form-label fw-semibold">
                            Destination
                        </label>

                        <input type="text"
                               id="destination"
                               name="destination"
                               class="form-control"
                               placeholder="Enter arrival city"
                               value="${fn:escapeXml(searchRequest.destination)}"
                               required>
                    </div>

                    <div class="col-12 col-md-2 d-grid">

                        <button type="submit"
                                class="btn btn-primary">
                            Search
                        </button>
                    </div>

                </div>

                <div class="d-flex justify-content-end mt-3">

                    <a href="${pageContext.request.contextPath}/flight/search"
                       class="btn btn-outline-secondary btn-sm">
                        Clear Search
                    </a>
                </div>

            </form>
        </div>
    </div>

    <c:if test="${searched}">

        <div class="card shadow-sm border-0">

            <div class="card-header bg-dark text-white">
                <h5 class="mb-0">Available Flights</h5>
            </div>

            <c:choose>

                <c:when test="${not empty flights}">

                    <div class="table-responsive">

                        <table class="table table-bordered table-hover
                                     align-middle text-center mb-0">

                            <thead class="table-light">

                            <tr>
                                <th>Flight ID</th>
                                <th>Flight Number</th>
                                <th>Source</th>
                                <th>Destination</th>
                                <th>Departure Time</th>
                                <th>Arrival Time</th>
                                <th>Capacity</th>
                                <th>Price Per Seat</th>
                                <th>Action</th>
                            </tr>

                            </thead>

                            <tbody>

                            <c:forEach var="flight"
                                       items="${flights}">

                                <tr>

                                    <td>
                                        <c:out value="${flight.flightId}" />
                                    </td>

                                    <td class="fw-semibold">
                                        <c:out value="${flight.flightNumber}" />
                                    </td>

                                    <td class="text-start">
                                        <c:out value="${flight.source}" />
                                    </td>

                                    <td class="text-start">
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

                                        <c:choose>

                                            <c:when test="${not empty sessionScope.loggedInUser}">

                                                <a href="${pageContext.request.contextPath}/bookings/new?flightId=${flight.flightId}"
                                                   class="btn btn-success btn-sm">
                                                    Book Now
                                                </a>
                                            </c:when>

                                            <c:otherwise>

                                                <a href="${pageContext.request.contextPath}/login?role=USER"
                                                   class="btn btn-primary btn-sm">
                                                    Login to Book
                                                </a>
                                            </c:otherwise>

                                        </c:choose>
                                    </td>

                                </tr>

                            </c:forEach>

                            </tbody>

                        </table>
                    </div>
                </c:when>

                <c:otherwise>

                    <div class="alert alert-warning text-center m-3 mb-0">
                        No flights found for the selected source and destination.
                    </div>
                </c:otherwise>

            </c:choose>

        </div>

    </c:if>

</main>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
</script>

</body>
</html>