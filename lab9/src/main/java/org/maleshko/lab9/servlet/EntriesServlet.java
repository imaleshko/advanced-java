package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.EntryDao;
import org.maleshko.lab9.dao.JournalDao;

import java.io.IOException;

@WebServlet("/entries")
public class EntriesServlet extends HttpServlet {

    private final JournalDao journalDao = new JournalDao();
    private final EntryDao entryDao = new EntryDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long journalId = Long.parseLong(req.getParameter("journalId"));
        req.setAttribute("journal", journalDao.findById(journalId));
        req.setAttribute("entries", entryDao.findByJournalId(journalId));
        req.getRequestDispatcher("/entries.jsp").forward(req, resp);
    }
}
