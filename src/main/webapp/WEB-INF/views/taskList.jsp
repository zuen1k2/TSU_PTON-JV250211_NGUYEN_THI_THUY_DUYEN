<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sach cong viec</title>
</head>
<body>
<h2> Danh sach cong viec</h2>
<button>
    <a href="tasks/add"> Them moi cong viec </a>
</button>
<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Ten Cong Viec</th>
        <th>Ten Nguoi Thuc Hien</th>
        <th>Ngay Het Han</th>
        <th>Do uu tien</th>
        <th>Mo Ta</th>
        <th>Trang Thai</th>
        <th>Hanh Dong</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="t" items="${tasks}">
        <tr>
            <td>${t.task_id}</td>
            <td>${t.task_name}</td>
            <td>${t.assignee_name}</td>
            <td>${t.due_date}</td>
            <td>${t.priority}</td>
            <td>${t.description}</td>
            <td>${t.status}</td>
            <td>
                <a href="tasks/edit/${t.task_id}"> Sua</a>
                <a href="tasks/delete/${t.task_id}" onclick="return confirm('Ban co chac chan muon xoa?')"> Xoa</a>
            </td>

        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
