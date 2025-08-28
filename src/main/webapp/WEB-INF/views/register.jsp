<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Register - WorkNest</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background-color: #f8f9fa; /* Light gray background */
        }
        .register-container {
            display: flex;
            background-color: #fff; /* White background for the card */
            border-radius: 8px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1); /* Subtle shadow */
            overflow: hidden; /* Ensures inner elements respect border-radius */
            max-width: 900px; /* Wider to accommodate potential illustration space */
            width: 90%; /* Responsive width */
        }
        .register-form-area {
            padding: 40px;
            flex: 1; /* Takes up available space */
            min-width: 350px; /* Minimum width for the form */
        }
        .register-illustration-area {
            flex: 1; /* Takes up available space */
            background-color: #f3f2ef; /* Light LinkedIn-like background */
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
            border-left: 1px solid #e0e0e0;
        }
        /* Hide illustration on small screens for better mobile experience */
        @media (max-width: 768px) {
            .register-illustration-area {
                display: none;
            }
            .register-container {
                max-width: 400px; /* Make card smaller on mobile */
            }
        }
    </style>
</head>
<body>
    <div class="register-container">
        <div class="register-form-area">
            <h2 class="mb-4">
                <img src="<c:url value='/resources/images/logo.jpg'/>" alt="WorkNest Logo" height="60" class="mr-2">
                Join WorkNest
            </h2>
            <h3 class="mb-5 text-muted">Make the most of your professional life</h3>

            <form action="<c:url value='/register'/>" method="post">
                <div class="form-group">
                    <label for="username" class="sr-only">Email or phone number</label>
                    <input type="text" class="form-control form-control-lg" id="username" name="username" placeholder="Email or phone number" required>
                </div>
                <div class="form-group">
                    <label for="password" class="sr-only">Password</label>
                    <input type="password" class="form-control form-control-lg" id="password" name="password" placeholder="Password" required>
                </div>
                 <div class="form-group">
                    <label for="role" class="sr-only">Register as:</label>
                    <select class="form-control form-control-lg" id="role" name="role">
                        <option value="USER">User</option>
                        <option value="ADMIN">Admin</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-success btn-lg btn-block">Agree & Join</button>
            </form>
            <div class="text-center mt-4">
                <p>Already on WorkNest? <a href="<c:url value='/login'/>">Sign in</a></p>
            </div>
            <c:if test="${not empty error}">
                <div class="alert alert-danger mt-3">${error}</div>
            </c:if>
        </div>
        <div class="register-illustration-area">
            <img src="<c:url value='/resources/images/company.jpg'/>" alt="Login Illustration" class="img-fluid" style="max-height: 500px;">
        </div>
    </div>

    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>