<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
    <!DOCTYPE html>
    <html>

    <head>
        <title>500 Internal Server Error</title>
    </head>

    <body>
        <h1>500 - Internal Server Error</h1>
        <p>Something went wrong.</p>
        <p>Error: ${pageContext.exception.message}</p>
        <a href="${pageContext.request.contextPath}/sweets">Go to Home</a>
    </body>

    </html>