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
    <title>Add New Flight</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

    <main class="container mt-5">

        <div class="d-flex justify-content-between align-items-center mb-4">
            <h1>Add New Flight</h1>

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

        <div class="row justify-content-center">

            <div class="col-md-8">

                <div class="card shadow">

                    <div class="card-header bg-primary text-white">
                        <h4 class="mb-0">Flight Details</h4>
                    </div>

                    <div class="card-body">

                        <!--
                            This form expects:
                            model.addAttribute("flight", new Flight());

                            It submits to:
                            POST /flights/add
                        -->
                        <form action="${pageContext.request.contextPath}/flights/add"
                              method="post">

                            <div class="mb-3">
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

                            <div class="row">

                                <div class="col-md-6 mb-3">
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

                                <div class="col-md-6 mb-3">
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

                            </div>

                            <div class="row">

                                <div class="col-md-6 mb-3">
                                    <label for="departureTime"
                                           class="form-label">
                                        Departure Time
                                    </label>

                                    <input type="text"
                                           id="departureTime"
                                           name="departureTime"
                                           class="form-control"
                                           value="${flight.departureTime}"
                                           placeholder="Example: 10:30 AM"
                                           maxlength="50"
                                           required>
                                </div>

                                <div class="col-md-6 mb-3">
                                    <label for="arrivalTime"
                                           class="form-label">
                                        Arrival Time
                                    </label>

                                    <input type="text"
                                           id="arrivalTime"
                                           name="arrivalTime"
                                           class="form-control"
                                           value="${flight.arrivalTime}"
                                           placeholder="Example: 01:45 PM"
                                           maxlength="50"
                                           required>
                                </div>

                            </div>

                            <div class="row">

                                <div class="col-md-6 mb-3">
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

                                <div class="col-md-6 mb-3">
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

                            <div class="d-flex justify-content-between mt-4">

                                <a href="${pageContext.request.contextPath}/login/admin-dashboard"
                                   class="btn btn-secondary">
                                    Cancel
                                </a>

                                <button type="submit"
                                        class="btn btn-primary">
                                    Add Flight
                                </button>

                            </div>

                        </form>

                    </div>

                </div>

            </div>

        </div>

    </main>

</body>
</html>