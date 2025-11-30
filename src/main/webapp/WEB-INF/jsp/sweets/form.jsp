<%@ include file="../common/header.jsp" %>

    <h2>${empty sweet ? 'Create Sweet' : 'Edit Sweet'}</h2>

    <form action="${pageContext.request.contextPath}/sweets/${empty sweet ? 'create' : 'edit'}" method="post">
        <c:if test="${not empty sweet}">
            <input type="hidden" name="id" value="${sweet.id}">
        </c:if>

        <div>
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" value="${sweet.name}" required>
        </div>

        <div>
            <label for="description">Description:</label>
            <textarea id="description" name="description">${sweet.description}</textarea>
        </div>

        <div>
            <label for="price">Price:</label>
            <input type="number" id="price" name="price" step="0.01" min="0" value="${sweet.price}" required>
        </div>

        <button type="submit">${empty sweet ? 'Create' : 'Update'}</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/sweets">Back to List</a>
    </p>

    <%@ include file="../common/footer.jsp" %>