package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.EntryDao;
import org.maleshko.lab9.entity.Entry;

import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/entries/edit")
public class EntryEditServlet extends HttpServlet {

    private final EntryDao entryDao = new EntryDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Entry entry = entryDao.findById(Long.parseLong(req.getParameter("id")));
        req.setAttribute("entry", entry);
        req.setAttribute("journalId", entry.getJournal().getId());
        req.getRequestDispatcher("/entry-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Long id = Long.parseLong(req.getParameter("id"));
        Entry entry = entryDao.findById(id);

        String name = req.getParameter("name");
        String content = req.getParameter("content");
        if (name == null || name.isBlank() || content == null || content.isBlank()) {
            req.setAttribute("error", "Заголовок і текст запису не можуть бути порожніми.");
            req.setAttribute("entry", entry);
            req.setAttribute("journalId", entry.getJournal().getId());
            req.getRequestDispatcher("/entry-form.jsp").forward(req, resp);
            return;
        }

        entry.setName(name.trim());
        entry.setContent(content.trim());
        entry.setUpdatedAt(LocalDate.now());
        entryDao.update(entry);

        resp.sendRedirect(req.getContextPath() + "/entries/view?id=" + id);
    }
}
