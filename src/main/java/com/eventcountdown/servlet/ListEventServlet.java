package com.eventcountdown.servlet;

import java.io.IOException;
import java.util.List;
import com.eventcountdown.dao.EventDAO;
import com.eventcountdown.model.Event;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/list")
public class ListEventServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Event> list = new EventDAO().getAllEvents();
        request.setAttribute("list", list);
        RequestDispatcher rd = request.getRequestDispatcher("list_events.jsp");
        rd.forward(request, response);
    }
}
