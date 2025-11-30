<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Sweets Shop</title>
</head>
<body>
    <header>
        <nav>
            <a href="${pageContext.request.contextPath}/sweets">Sweets</a>
            <c:if test="${not empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/profile">Profile</a>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
                <span>Welcome, ${sessionScope.user.email}</span>
            </c:if>
            <c:if test="${empty sessionScope.user}">
                <a href="${pageContext.request.contextPath}/login">Login</a>
                <a href="${pageContext.request.contextPath}/register">Register</a>
            </c:if>
        </nav>
        <hr>
    </header>
    <main>
        <c:if test="${not empty message}">
            <div style="color: green;">${message}</div>
        </c:if>
        <c:if test="${not empty error}">
            <div style="color: red;">${error}</div>
        </c:if>
