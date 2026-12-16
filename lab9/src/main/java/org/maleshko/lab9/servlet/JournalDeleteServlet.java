package org.maleshko.lab9.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.JournalDao;

import java.io.IOException;

@WebServlet("/journals/delete")
public class JournalDeleteServlet extends HttpServlet {

    private final JournalDao journalDao = new JournalDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        journalDao.deleteById(Long.parseLong(req.getParameter("id")));
        resp.sendRedirect(req.getContextPath() + "/journals");
    }
}
