package com.eventcountdown.servlet;

import java.io.IOException;
import com.eventcountdown.dao.EventDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/delete")
public class DeleteEventServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        new EventDAO().deleteEvent(id);
        response.sendRedirect("list");
    }
}
