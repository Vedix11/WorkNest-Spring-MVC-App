<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Admin Dashboard - WorkNest</title>
    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <!-- Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.1/css/all.min.css">
    <style>
        .info-box {
            color: white;
            border-radius: .25rem;
            padding: 15px;
            margin-bottom: 20px;
        }
        .info-box .icon {
            display: inline-block;
            text-align: center;
            width: 50px;
            font-size: 2.5rem;
        }
        .info-box .info-box-content {
            display: inline-block;
            padding: 0 10px;
        }
        .info-box .info-box-text {
            display: block;
        }
        .info-box .info-box-number {
            display: block;
            font-weight: bold;
            font-size: 24px;
        }
    </style>
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <a class="navbar-brand" href="#">WorkNest</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav ml-auto">
                <li class="nav-item">
                    <a class="nav-link" href="<c:url value='/logout'/>">Logout</a>
                </li>
            </ul>
        </div>
    </nav>

    <div class="container-fluid mt-4">
        <div class="row">
            <!-- Main Content -->
            <main role="main" class="col-md-12">
                <h2 class="mb-4">Dashboard</h2>

                <!-- Info Boxes -->
                <div class="row">
                    <div class="col-md-3">
                        <div class="info-box bg-warning">
                            <span class="icon"><i class="fas fa-clock"></i></span>
                            <div class="info-box-content">
                                <span class="info-box-text">Pending Tasks</span>
                                <span class="info-box-number">${pendingTasks.size()}</span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="info-box bg-info">
                            <span class="icon"><i class="fas fa-spinner"></i></span>
                            <div class="info-box-content">
                                <span class="info-box-text">In Progress</span>
                                <span class="info-box-number">${inProgressTasks.size()}</span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="info-box bg-success">
                            <span class="icon"><i class="fas fa-check-circle"></i></span>
                            <div class="info-box-content">
                                <span class="info-box-text">Completed</span>
                                <span class="info-box-number">${completedTasks.size()}</span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="info-box bg-danger">
                            <span class="icon"><i class="fas fa-exclamation-triangle"></i></span>
                            <div class="info-box-content">
                                <span class="info-box-text">Delayed</span>
                                <span class="info-box-number">${delayedTasks.size()}</span>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Create Task and Task List -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="card">
                            <div class="card-header">
                                <h4>Create New Task</h4>
                            </div>
                            <div class="card-body">
                                <form action="<c:url value='/admin/tasks/create'/>" method="post">
                                    <div class="form-group">
                                        <label for="title">Title:</label>
                                        <input type="text" class="form-control" id="title" name="title" required>
                                    </div>
                                    <div class="form-group">
                                        <label for="description">Description:</label>
                                        <textarea class="form-control" id="description" name="description" rows="3"></textarea>
                                    </div>
                                    <div class="form-group">
                                        <label for="startDate">Start Date:</label>
                                        <input type="date" class="form-control" id="startDate" name="startDate" required>
                                    </div>
                                    <div class="form-group">
                                        <label for="dueDate">Due Date:</label>
                                        <input type="date" class="form-control" id="dueDate" name="dueDate" required>
                                    </div>
                                    <div class="form-group">
                                        <label for="userId">Assign To:</label>
                                        <select class="form-control" id="userId" name="userId" required>
                                            <option value="">-- Select User --</option>
                                            <c:forEach var="user" items="${users}">
                                                <option value="${user.id}">${user.username}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <button type="submit" class="btn btn-primary btn-block">Create Task</button>
                                </form>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-8">
                        <div class="card">
                             <div class="card-header">
                                <h4>All Tasks</h4>
                            </div>
                            <div class="card-body">
                                <table class="table table-striped">
                                    <thead>
                                        <tr>
                                            <th>Title</th>
                                            <th>Assigned To</th>
                                            <th>Due Date</th>
                                            <th>Status</th>
                                            <th>Comments</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="task" items="${pendingTasks}">
                                            <tr>
                                                <td>${task.title}</td>
                                                <td>${task.assignedTo.username}</td>
                                                <td><fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/></td>
                                                <td><span class="badge badge-warning">${task.status}</span></td>
                                                <td>${task.comments}</td>
                                            </tr>
                                        </c:forEach>
                                         <c:forEach var="task" items="${inProgressTasks}">
                                            <tr>
                                                <td>${task.title}</td>
                                                <td>${task.assignedTo.username}</td>
                                                <td><fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/></td>
                                                <td><span class="badge badge-info">${task.status}</span></td>
                                                <td>${task.comments}</td>
                                            </tr>
                                        </c:forEach>
                                        <c:forEach var="task" items="${completedTasks}">
                                            <tr>
                                                <td>${task.title}</td>
                                                <td>${task.assignedTo.username}</td>
                                                <td><fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/></td>
                                                <td><span class="badge badge-success">${task.status}</span></td>
                                                <td>${task.comments}</td>
                                            </tr>
                                        </c:forEach>
                                        <c:forEach var="task" items="${delayedTasks}">
                                            <tr>
                                                <td>${task.title}</td>
                                                <td>${task.assignedTo.username}</td>
                                                <td><fmt:formatDate value="${task.dueDate}" pattern="yyyy-MM-dd"/></td>
                                                <td><span class="badge badge-danger">DELAYED</span></td>
                                                <td>${task.comments}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>
            </main>
        </div>
    </div>
</body>
</html>