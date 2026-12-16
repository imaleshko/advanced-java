package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.EntryDao;
import org.maleshko.lab9.dao.JournalDao;
import org.maleshko.lab9.entity.Entry;
import org.maleshko.lab9.entity.Journal;

import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/entries/new")
public class EntryCreateServlet extends HttpServlet {

    private final JournalDao journalDao = new JournalDao();
    private final EntryDao entryDao = new EntryDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("journalId", Long.parseLong(req.getParameter("journalId")));
        req.getRequestDispatcher("/entry-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Long journalId = Long.parseLong(req.getParameter("journalId"));

        String name = req.getParameter("name");
        String content = req.getParameter("content");
        if (name == null || name.isBlank() || content == null || content.isBlank()) {
            req.setAttribute("error", "Заголовок і текст запису не можуть бути порожніми.");
            req.setAttribute("journalId", journalId);
            req.getRequestDispatcher("/entry-form.jsp").forward(req, resp);
            return;
        }

        Journal journal = journalDao.findById(journalId);
        LocalDateTime now = LocalDateTime.now();

        Entry entry = new Entry();
        entry.setName(name.trim());
        entry.setContent(content.trim());
        entry.setUpdatedAt(now.toLocalDate());
        entry.setJournal(journal);
        entryDao.create(entry);

        journal.setUpdatedAt(now);
        journalDao.update(journal);

        resp.sendRedirect(req.getContextPath() + "/entries?journalId=" + journalId);
    }
}
