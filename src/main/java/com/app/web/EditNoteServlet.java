package com.app.web;

import com.app.dao.NoteDAO;
import com.app.model.Note;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/edit-note")
public class EditNoteServlet extends HttpServlet {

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

        String idStr = req.getParameter("id");
        if (idStr == null) {
            resp.sendRedirect(req.getContextPath() + "/notes");
            return;
        }

        int noteId = Integer.parseInt(idStr);
        Note note = noteDAO.findOne(noteId, userId);

        if (note == null) {
            resp.sendRedirect(req.getContextPath() + "/notes");
            return;
        }

        req.setAttribute("note", note);
        req.getRequestDispatcher("/WEB-INF/views/editNote.jsp").forward(req, resp);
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

        int noteId = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title") == null ? "" : req.getParameter("title").trim();
        String content = req.getParameter("content") == null ? "" : req.getParameter("content").trim();

        if (!title.isEmpty() && !content.isEmpty()) {
            noteDAO.update(noteId, userId, title, content);
        }

        resp.sendRedirect(req.getContextPath() + "/notes");
    }
}