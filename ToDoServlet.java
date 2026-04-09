package za.ac.tut.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class ToDoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Initial load of To-Do List page
        HttpSession session = request.getSession();

        List<String> tasks = (List<String>) session.getAttribute("tasks");
        if (tasks == null) {
            tasks = new ArrayList<String>();
            session.setAttribute("tasks", tasks);
        }

        request.setAttribute("tasks", tasks);
        request.getRequestDispatcher("todo.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        List<String> tasks = (List<String>) session.getAttribute("tasks");

        if (tasks == null) {
            tasks = new ArrayList<String>();
            session.setAttribute("tasks", tasks);
        }

        String action = request.getParameter("action");
        String message = ""; // Initialize message

        if ("add".equals(action)) {
            String task = request.getParameter("task");
            if (task != null && !task.trim().isEmpty()) {
                tasks.add(task);
                message = "Task added successfully!";
            }
        } else if ("delete".equals(action)) {
            try {
                int index = Integer.parseInt(request.getParameter("index"));
                if (index >= 0 && index < tasks.size()) {
                    String removedTask = tasks.remove(index);
                     message = "Task '" + removedTask + "' has been deleted!";
                }
            } catch (Exception e) {
               message = "Failed to delete task!";
            }
        }

        // Update request attribute and forward to JSP
        request.setAttribute("tasks", tasks);
        session.setAttribute("message", message);
        request.getRequestDispatcher("todo.jsp").forward(request, response);
    }
}