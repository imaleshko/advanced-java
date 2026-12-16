package org.maleshko.lab9.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.EntryDao;

import java.io.IOException;

@WebServlet("/entries/delete")
public class EntryDeleteServlet extends HttpServlet {

    private final EntryDao entryDao = new EntryDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        entryDao.deleteById(Long.parseLong(req.getParameter("id")));
        resp.sendRedirect(req.getContextPath() + "/entries?journalId=" + req.getParameter("journalId"));
    }
}
