<%@ include file="../common/header.jsp" %>

    <h2>Reset Password</h2>

    <form action="${pageContext.request.contextPath}/reset-password" method="post">
        <input type="hidden" name="token" value="${token}">
        <div>
            <label for="password">New Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div>
            <label for="confirmPassword">Confirm New Password:</label>
            <input type="password" id="confirmPassword" name="confirmPassword" required>
        </div>
        <button type="submit">Reset Password</button>
    </form>

    <%@ include file="../common/footer.jsp" %>