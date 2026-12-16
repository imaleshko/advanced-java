package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.JournalDao;
import org.maleshko.lab9.entity.Journal;

import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/journals/new")
public class JournalCreateServlet extends HttpServlet {

    private final JournalDao journalDao = new JournalDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/journal-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");

        if (name == null || name.isBlank()) {
            req.setAttribute("error", "Назва щоденника не може бути порожньою.");
            req.getRequestDispatcher("/journal-form.jsp").forward(req, resp);
            return;
        }

        Journal journal = new Journal();
        journal.setName(name.trim());
        journal.setUpdatedAt(LocalDateTime.now());
        journalDao.create(journal);

        resp.sendRedirect(req.getContextPath() + "/entries?journalId=" + journal.getId());
    }
}
