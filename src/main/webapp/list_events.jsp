<%@ page import="java.util.*, com.eventcountdown.model.Event" %>
<html>
<head>
    <title>Event Countdown Tracker</title>
    
</head>
<body>
    <h2>Event List</h2>
    <a href="add_event.jsp">Add New Event</a>
    <table border="1" cellpadding="5">
        <tr><th>ID</th><th>Name</th><th>Date</th><th>Actions</th></tr>
        <%
            List<Event> list = (List<Event>) request.getAttribute("list");
            for (Event e : list) {
        %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getName() %></td>
            <td><%= e.getDate() %></td>
            <td>
                <a href="edit_event.jsp?id=<%= e.getId() %>">Edit</a> |
                <a href="delete?id=<%= e.getId() %>">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</body>
</html>
