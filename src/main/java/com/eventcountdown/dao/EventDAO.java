package com.eventcountdown.dao;

import java.sql.*;
import java.util.*;
import com.eventcountdown.model.Event;

public class EventDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/eventdb";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";

    private static final String INSERT_EVENT_SQL = "INSERT INTO events (name, date) VALUES (?, ?)";
    private static final String SELECT_ALL_EVENTS = "SELECT * FROM events";
    private static final String SELECT_EVENT_BY_ID = "SELECT * FROM events WHERE id = ?";
    private static final String UPDATE_EVENT_SQL = "UPDATE events SET name = ?, date = ? WHERE id = ?";
    private static final String DELETE_EVENT_SQL = "DELETE FROM events WHERE id = ?";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertEvent(Event event) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_EVENT_SQL)) {
            ps.setString(1, event.getName());
            ps.setString(2, event.getDate());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_EVENTS);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                events.add(new Event(rs.getInt("id"), rs.getString("name"), rs.getString("date")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return events;
    }

    public Event getEventById(int id) {
        Event event = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_EVENT_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                event = new Event(rs.getInt("id"), rs.getString("name"), rs.getString("date"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return event;
    }

    public boolean updateEvent(Event event) {
        boolean rowUpdated = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_EVENT_SQL)) {
            ps.setString(1, event.getName());
            ps.setString(2, event.getDate());
            ps.setInt(3, event.getId());
            rowUpdated = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowUpdated;
    }

    public boolean deleteEvent(int id) {
        boolean rowDeleted = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_EVENT_SQL)) {
            ps.setInt(1, id);
            rowDeleted = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rowDeleted;
    }
}
