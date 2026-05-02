<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Book</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
<div class="container">
    <h1>Update Book Details</h1>
    <form action="/books/update/${book.id}" method="post">
        <input type="hidden" name="id" value="${book.id}">
        <div class="form-group">
            <label for="title">Book Title:</label>
            <input type="text" id="title" name="title" class="form-control" value="${book.title}" required>
        </div>
        <div class="form-group">
            <label for="isbn">ISBN:</label>
            <input type="text" id="isbn" name="isbn" class="form-control" value="${book.isbn}" required>
        </div>
        <div class="form-group">
            <label for="author">Author:</label>
            <select id="author" name="author" class="form-control" required>
                <c:forEach var="author" items="${authors}">
                    <option value="${author.id}" ${author.id == book.author.id ? 'selected' : ''}>${author.name}</option>
                </c:forEach>
            </select>
        </div>
        <button type="submit" class="btn">Update Book</button>
        <a href="/books" class="btn btn-danger">Cancel</a>
    </form>
</div>
</body>
</html>
