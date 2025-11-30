<%@ include file="../common/header.jsp" %>

    <h2>Login</h2>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <div>
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>
        </div>
        <div>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <button type="submit">Login</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/forgot-password">Forgot Password?</a>
    </p>

    <%@ include file="../common/footer.jsp" %>