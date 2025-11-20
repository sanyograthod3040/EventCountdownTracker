<%@ page import="com.eventcountdown.dao.EventDAO, com.eventcountdown.model.Event" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    Event e = new EventDAO().getEventById(id);
%>
<html>
<head><title>Edit Event</title>
</head>
<body>
<h2>Edit Event</h2>
<form action="update" method="post">
    <input type="hidden" name="id" value="<%= e.getId() %>">
    Name: <input type="text" name="name" value="<%= e.getName() %>"><br><br>
    Date: <input type="text" name="date" value="<%= e.getDate() %>"><br><br>
    <input type="submit" value="Update">
</form>
</body>
</html>
