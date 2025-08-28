<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>My Tasks - WorkNest</title>
    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <a class="navbar-brand" href="#">WorkNest</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav mr-auto">
                 <li class="nav-item">
                    <span class="navbar-text">Welcome, ${user.username}!</span>
                </li>
            </ul>
            <ul class="navbar-nav ml-auto">
                <li class="nav-item">
                    <a class="nav-link" href="<c:url value='/logout'/>">Logout</a>
                </li>
            </ul>
        </div>
    </nav>

    <div class="container mt-4">
        <h2 class="mb-4">My Assigned Tasks</h2>

        <c:if test="${empty tasks}">
            <div class="alert alert-info">You have no tasks assigned to you. Great job!</div>
        </c:if>

        <div class="row">
            <c:forEach var="task" items="${tasks}">
                <div class="col-md-6 mb-4">
                    <div class="card">
                        <div class="card-header">
                            <h5 class="mb-0">${task.title}</h5>
                        </div>
                        <div class="card-body">
                            <p class="card-text">${task.description}</p>
                            <p class="card-text">
                                <small class="text-muted">
                                    Due Date: <fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/>
                                </small>
                            </p>
                            <p>
                                <c:choose>
                                    <c:when test="${task.status == 'PENDING'}">
                                        <span class="badge badge-warning">Pending</span>
                                    </c:when>
                                    <c:when test="${task.status == 'IN_PROGRESS'}">
                                        <span class="badge badge-info">In Progress</span>
                                    </c:when>
                                    <c:when test="${task.status == 'COMPLETED'}">
                                        <span class="badge badge-success">Completed</span>
                                    </c:when>
                                </c:choose>
                            </p>
                            <hr>
                            <!-- Update Status Form -->
                            <form action="<c:url value='/user/tasks/update'/>" method="post" class="form-inline mb-3">
                                <input type="hidden" name="taskId" value="${task.id}">
                                <label for="status-${task.id}" class="mr-2">Change Status:</label>
                                <select name="status" id="status-${task.id}" class="form-control mr-2" onchange="this.form.submit()">
                                    <option value="IN_PROGRESS" ${task.status == 'IN_PROGRESS' ? 'selected' : ''}>In Progress</option>
                                    <option value="COMPLETED" ${task.status == 'COMPLETED' ? 'selected' : ''}>Completed</option>
                                </select>
                            </form>

                            <!-- Add Comment Form -->
                            <form action="<c:url value='/user/tasks/comment'/>" method="post">
                                <input type="hidden" name="taskId" value="${task.id}">
                                <div class="form-group">
                                    <label for="comments-${task.id}">Comments:</label>
                                    <textarea name="comments" id="comments-${task.id}" class="form-control" rows="2">${task.comments}</textarea>
                                </div>
                                <button type="submit" class="btn btn-primary btn-sm">Save Comment</button>
                            </form>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
</body>
</html>