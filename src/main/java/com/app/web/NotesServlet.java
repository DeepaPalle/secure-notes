package com.app.web;

import com.app.dao.NoteDAO;
import com.app.model.Note;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.util.List;

@WebServlet("/notes")
public class NotesServlet extends HttpServlet {

    private final NoteDAO noteDAO = new NoteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        List<Note> notes = noteDAO.findByUser(userId);

        req.setAttribute("notes", notes);
        req.getRequestDispatcher("/WEB-INF/views/notes.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, java.io.IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        String action = req.getParameter("action");
        if ("add".equals(action)) {
            String title = req.getParameter("title") == null ? "" : req.getParameter("title").trim();
            String content = req.getParameter("content") == null ? "" : req.getParameter("content").trim();
            if (!title.isEmpty() && !content.isEmpty()) {
                noteDAO.add(userId, title, content);
            }
        } else if ("delete".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                int noteId = Integer.parseInt(idStr);
                noteDAO.delete(noteId, userId);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/notes");
    }
}