<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update User Profile</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

    <%@ include file="navbar.jsp" %>

    <main class="container mt-5">

        <div class="row justify-content-center">
            <div class="col-md-7">

                <div class="card shadow">

                    <div class="card-header bg-primary text-white text-center">
                        <h3>Update User Details</h3>
                    </div>

                    <div class="card-body">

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

                        <form action="${pageContext.request.contextPath}/users/update"
                              method="post">

                            <!-- Email is used as the user identifier -->
                            <div class="mb-3">
                                <label for="email" class="form-label">
                                    Email
                                </label>

                                <input type="email"
                                       id="email"
                                       name="email"
                                       class="form-control"
                                       value="${user.email}"
                                       readonly
                                       required>

                                <div class="form-text">
                                    Email cannot be changed because it identifies the user.
                                </div>
                            </div>

                            <div class="mb-3">
                                <label for="password" class="form-label">
                                    Password
                                </label>

                                <input type="password"
                                       id="password"
                                       name="password"
                                       class="form-control"
                                       value="${user.password}"
                                       minlength="6"
                                       required>
                            </div>

                            <!-- Only administrators should be able to change roles -->
                            <c:choose>

                                <c:when test="${sessionScope.userRole eq 'ADMIN'}">

                                    <div class="mb-3">
                                        <label for="role" class="form-label">
                                            Role
                                        </label>

                                        <select id="role"
                                                name="role"
                                                class="form-select"
                                                required>

                                            <option value="USER"
                                                ${user.role eq 'USER' ? 'selected' : ''}>
                                                USER
                                            </option>

                                            <option value="ADMIN"
                                                ${user.role eq 'ADMIN' ? 'selected' : ''}>
                                                ADMIN
                                            </option>

                                        </select>
                                    </div>

                                </c:when>

                                <c:otherwise>

                                    <!-- Normal users cannot promote themselves -->
                                    <input type="hidden"
                                           name="role"
                                           value="${user.role}">

                                    <div class="mb-3">
                                        <label class="form-label">
                                            Role
                                        </label>

                                        <input type="text"
                                               class="form-control"
                                               value="${user.role}"
                                               readonly>
                                    </div>

                                </c:otherwise>

                            </c:choose>

                            <div class="d-flex justify-content-between mt-4">

                                <c:choose>

                                    <c:when test="${sessionScope.userRole eq 'ADMIN'}">
                                        <a href="${pageContext.request.contextPath}/login/admin-dashboard"
                                           class="btn btn-secondary">
                                            Back
                                        </a>
                                    </c:when>

                                    <c:otherwise>
                                        <a href="${pageContext.request.contextPath}/login/user-dashboard"
                                           class="btn btn-secondary">
                                            Back
                                        </a>
                                    </c:otherwise>

                                </c:choose>

                                <button type="submit"
                                        class="btn btn-primary">
                                    Update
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