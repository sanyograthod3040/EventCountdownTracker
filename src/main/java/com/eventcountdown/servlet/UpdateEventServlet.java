package com.eventcountdown.servlet;

import java.io.IOException;

import com.eventcountdown.dao.EventDAO;
import com.eventcountdown.model.Event;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/update")
public class UpdateEventServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String date = request.getParameter("date");

        Event event = new Event(id, name, date);
        new EventDAO().updateEvent(event);
        response.sendRedirect("list");
    }
}
