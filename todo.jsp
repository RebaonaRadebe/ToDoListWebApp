<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page session="true" %>

<%
    // Get tasks from session
    List<String> tasks = (List<String>) session.getAttribute("tasks");
    if (tasks == null) {
        tasks = new ArrayList<String>();
        session.setAttribute("tasks", tasks);
    }

    // Display feedback message
    String message = (String) session.getAttribute("message");
    if (message != null && !message.isEmpty()) {
%>
    <p style="color: green; font-weight: bold;"><%= message %></p>
<%
        // Remove message after displaying once
        session.removeAttribute("message");
    }
%>

<html>
<head>
    <title>Simple To-Do List</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
<h1>My To-Do List</h1>

<!-- Add new task -->
<form action="ToDoServlet.do" method="POST">
    <input type="text" name="task" placeholder="Enter task" required>
    <button type="submit" name="action" value="add">Add Task</button>
</form>

<!-- Show tasks -->
<ul>
<%
    for (int i = 0; i < tasks.size(); i++) {
%>
    <li>
        <%= tasks.get(i) %>
        <!-- Delete button -->
        <form style="display:inline;" action="ToDoServlet.do" method="POST">
            <input type="hidden" name="index" value="<%=i%>">
            <button type="submit" name="action" value="delete">Delete</button>
        </form>
    </li>
<%
    }
%>
</ul>

<ol>
    <li><a href="index.html">Home</a></li>
</ol>

</body>
</html>