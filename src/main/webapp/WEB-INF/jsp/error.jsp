<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
<div class="container">
    <div class="alert alert-danger">
        <h2>An Error Occurred</h2>
        <p>${error}</p>
        <br>
        <a href="/books" class="btn">Return to Book List</a>
    </div>
</div>
</body>
</html>
