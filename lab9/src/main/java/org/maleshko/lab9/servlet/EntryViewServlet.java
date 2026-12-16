package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.EntryDao;
import org.maleshko.lab9.entity.Entry;

import java.io.IOException;

@WebServlet("/entries/view")
public class EntryViewServlet extends HttpServlet {

    private final EntryDao entryDao = new EntryDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Entry entry = entryDao.findById(Long.parseLong(req.getParameter("id")));
        req.setAttribute("entry", entry);
        req.setAttribute("journalId", entry.getJournal().getId());
        req.getRequestDispatcher("/entry.jsp").forward(req, resp);
    }
}
