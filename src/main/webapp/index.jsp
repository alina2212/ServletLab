<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hi World!" %>
</h1>
<br/>

<a href="hello-servlet">Hello Servlet</a>

<h2>Enter a number:</h2>
<form action="number" method="post">
    <label>
        <input type="number" name="number" required>
    </label>

    <button type="submit" formaction="multiply">Show Result</button>
    <button type="submit" formaction="sendEmail">Send by Email</button>
</form>

<%
    String result = (String) request.getAttribute("result");
    if (result != null) {
%>
<p>Result: <strong><%= result %></strong></p>
<%
    }
%>

</body>
</html>