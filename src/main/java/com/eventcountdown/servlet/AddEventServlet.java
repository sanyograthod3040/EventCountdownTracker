package com.eventcountdown.servlet;

import java.io.IOException;
import com.eventcountdown.dao.EventDAO;
import com.eventcountdown.model.Event;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/add")
public class AddEventServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String date = request.getParameter("date");

        Event event = new Event(name, date);
        new EventDAO().insertEvent(event);
        response.sendRedirect("list");
    }
}
