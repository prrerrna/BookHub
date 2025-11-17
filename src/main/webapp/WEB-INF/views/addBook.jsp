<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Book</title>
</head>
<body>
<h2>Add a book</h2>
<form action="${pageContext.request.contextPath}/book/add" method="post">
    <table>
        <tr>
            <td>Title:</td>
            <td><input type="text" name="title" required/></td>
        </tr>
        <tr>
            <td>Author:</td>
            <td><input type="text" name="author" required/></td>
        </tr>
        <tr>
            <td>Price:</td>
            <td><input type="number" step="0.01" name="price" required/></td>
        </tr>
        <tr>
            <td colspan="2"><input type="submit" value="Add Book"/></td>
        </tr>
    </table>
</form>
<p><a href="${pageContext.request.contextPath}/book/list">View all books</a></p>
</body>
</html>