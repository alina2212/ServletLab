<%@ include file="../common/header.jsp" %>

    <h2>Sweets List</h2>

    <p>
        <a href="${pageContext.request.contextPath}/sweets/create">Add New Sweet</a> |
        <a href="${pageContext.request.contextPath}/sweets/xml/download">Download XML</a>
    </p>

    <form action="${pageContext.request.contextPath}/sweets/xml/upload" method="post" enctype="multipart/form-data">
        <input type="file" name="file" accept=".xml" required>
        <button type="submit">Import XML</button>
    </form>

    <table border="1" id="sweetsTable">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Description</th>
                <th>Price</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="sweet" items="${sweets}">
                <tr>
                    <td>${sweet.id}</td>
                    <td>${sweet.name}</td>
                    <td>${sweet.description}</td>
                    <td>${sweet.price}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/sweets/edit?id=${sweet.id}">Edit</a>
                        <form action="${pageContext.request.contextPath}/sweets/delete" method="post"
                            style="display:inline;">
                            <input type="hidden" name="id" value="${sweet.id}">
                            <button type="submit" onclick="return confirm('Are you sure?')">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <button id="loadMoreBtn" onclick="loadMore()">Load More</button>

    <script>
        let page = 1;
        const size = 10;

        function loadMore() {
            page++;
            fetch('${pageContext.request.contextPath}/sweets?page=' + page + '&size=' + size)
                .then(response => response.json())
                .then(data => {
                    if (data.length === 0) {
                        document.getElementById('loadMoreBtn').style.display = 'none';
                        return;
                    }

                    const tbody = document.querySelector('#sweetsTable tbody');
                    data.forEach(sweet => {
                        const tr = document.createElement('tr');
                        tr.innerHTML = `
                            <td>${sweet.id}</td>
                            <td>${sweet.name}</td>
                            <td>${sweet.description}</td>
                            <td>${sweet.price}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/sweets/edit?id=${sweet.id}">Edit</a>
                                <form action="${pageContext.request.contextPath}/sweets/delete" method="post" style="display:inline;">
                                    <input type="hidden" name="id" value="${sweet.id}">
                                    <button type="submit" onclick="return confirm('Are you sure?')">Delete</button>
                                </form>
                            </td>
                        `;
                        tbody.appendChild(tr);
                    });
                })
                .catch(error => console.error('Error loading more sweets:', error));
        }
    </script>

    <%@ include file="../common/footer.jsp" %>