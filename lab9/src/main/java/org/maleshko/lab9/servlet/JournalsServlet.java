package org.maleshko.lab9.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.maleshko.lab9.dao.JournalDao;

import java.io.IOException;

@WebServlet(urlPatterns = {"", "/journals"})
public class JournalsServlet extends HttpServlet {

    private final JournalDao journalDao = new JournalDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("journals", journalDao.findAll());
        req.getRequestDispatcher("/journals.jsp").forward(req, resp);
    }
}
