<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Cap nhat cong viec </title>
    <style>
        .error{
            color: red;
        }
    </style>
</head>
<body>
<h2> Cap nhat cong viec</h2>
<form:form action="/tasks/edit/${task.task_id}" modelAttribute="task" method="post">
    <input name="id" type="hidden" value="${task.task_id}"/>
    <form:label path="task_name"/> Ten cong viec
    <form:input path="task_name"/>
    <form:errors path="task_name" cssClass="error"/>
    <br>
    <form:label path="assignee_name"/>Ten nguoi thuc hien
    <form:input path="assignee_name"/>
    <form:errors path="assignee_name" cssClass="error"/>
    <br>
    <form:label path="due_date"/> Ngay het han
    <form:input path="due_date" type="date"/>
    <form:errors path="due_date" cssClass="error"/>
    <br>
    <form:label path="priority"/> Do uu tien
    <form:input path="priority"/>
    <form:errors path="priority" cssClass="error"/>
    <br>
    <form:label path="description"/>Mo ta
    <form:input path="description"/>
    <form:errors path="description" cssClass="error"/>
    <br>
    <form:label path="status"/> Trang thai
    <form:input path="status"/>
    <form:errors path="status" cssClass="error"/>
    <button type="submit"> Cap nhat cong viec</button>
</form:form>

<c:if test="${not empty message}">
    <script>
        alert("${message}")
    </script>

</c:if>
</body>
</html>
