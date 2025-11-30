<%@ include file="../common/header.jsp" %>

    <h2>Forgot Password</h2>

    <form action="${pageContext.request.contextPath}/forgot-password" method="post">
        <div>
            <label for="email">Enter your email:</label>
            <input type="email" id="email" name="email" required>
        </div>
        <button type="submit">Send Reset Link</button>
    </form>

    <%@ include file="../common/footer.jsp" %>