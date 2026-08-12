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
    <title>User Registration</title>

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

    <!-- Common navigation bar -->
    <jsp:include page="navbar.jsp" />

    <main class="container mt-5 mb-5">

        <div class="row justify-content-center">

            <div class="col-md-6">

                <div class="card shadow">

                    <div class="card-header bg-primary text-white text-center">
                        <h3 class="mb-0">Create User Account</h3>
                    </div>

                    <div class="card-body">

                        <!-- Success message -->
                        <c:if test="${not empty successMessage}">
                            <div class="alert alert-success alert-dismissible fade show">
                                <c:out value="${successMessage}" />

                                <button type="button"
                                    class="btn-close"
                                    data-bs-dismiss="alert">
                                </button>
                            </div>
                        </c:if>

                        <!-- Error message -->
                        <c:if test="${not empty errorMessage}">
                            <div class="alert alert-danger alert-dismissible fade show">
                                <c:out value="${errorMessage}" />

                                <button type="button"
                                    class="btn-close"
                                    data-bs-dismiss="alert">
                                </button>
                            </div>
                        </c:if>

                        <form action="${pageContext.request.contextPath}/users/register"
                              method="post">

                            <!-- Email -->
                            <div class="mb-3">
                                <label for="email" class="form-label">
                                    Email Address
                                </label>

                                <input type="email"
                                       id="email"
                                       name="email"
                                       class="form-control"
                                       value="${user.email}"
                                       placeholder="Enter your email"
                                       maxlength="100"
                                       required>
                            </div>

                            <!-- Password -->
                            <div class="mb-3">
                                <label for="password" class="form-label">
                                    Password
                                </label>

                                <input type="password"
                                       id="password"
                                       name="password"
                                       class="form-control"
                                       placeholder="Enter your password"
                                       minlength="6"
                                       maxlength="255"
                                       required>
                            </div>

                            <!-- Confirm password -->
                            <div class="mb-3">
                                <label for="confirmPassword" class="form-label">
                                    Confirm Password
                                </label>

                                <input type="password"
                                       id="confirmPassword"
                                       name="confirmPassword"
                                       class="form-control"
                                       placeholder="Re-enter your password"
                                       minlength="6"
                                       maxlength="255"
                                       required>
                            </div>

                            <!-- Public registration always creates USER account -->
                            <input type="hidden" name="role" value="USER">

                            <div class="d-grid">
                                <button type="submit"
                                        class="btn btn-primary">
                                    Register
                                </button>
                            </div>

                        </form>

                        <hr>

                        <div class="text-center">
                            <p class="mb-2">
                                Already have an account?
                            </p>

                            <a href="${pageContext.request.contextPath}/login?role=USER"
                               class="btn btn-outline-success">
                                Login
                            </a>

                            <a href="${pageContext.request.contextPath}/home"
                               class="btn btn-outline-secondary">
                                Home
                            </a>
                        </div>

                    </div>

                </div>

            </div>

        </div>

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>