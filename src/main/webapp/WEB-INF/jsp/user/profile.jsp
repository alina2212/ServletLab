<%@ include file="../common/header.jsp" %>

    <h2>User Profile</h2>

    <div>
        <p><strong>Email:</strong> ${sessionScope.user.email}</p>
        <p><strong>Role:</strong> ${sessionScope.user.role}</p>
        <p><strong>Verified:</strong> ${sessionScope.user.verified ? 'Yes' : 'No'}</p>
    </div>

    <h3>Avatar</h3>
    <c:if test="${not empty sessionScope.user.avatarPath}">
        <img src="${pageContext.request.contextPath}/uploads/${sessionScope.user.avatarPath}" alt="Avatar" width="150">
    </c:if>

    <h3>Update Avatar</h3>
    <form action="${pageContext.request.contextPath}/profile" method="post" enctype="multipart/form-data">
        <div>
            <label for="avatar">Select Image:</label>
            <input type="file" id="avatar" name="avatar" accept="image/*" required>
        </div>
        <button type="submit">Upload</button>
    </form>

    <%@ include file="../common/footer.jsp" %>