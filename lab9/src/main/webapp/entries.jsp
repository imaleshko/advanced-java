<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab9.entity.Journal" %>
<%@ page import="org.maleshko.lab9.entity.Entry" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    Journal journal = (Journal) request.getAttribute("journal");
    List<Entry> entries = (List<Entry>) request.getAttribute("entries");
    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    String path = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title><%= journal.getName() %>
        </title>
        <link rel="stylesheet" href="<%= path %>/style.css">
    </head>
    <body>
        <div class="container">
            <header class="header">
                <h1><%= journal.getName() %>
                </h1>
                <div class="header-actions">
                    <a href="<%= path %>/journals" class="button">
                        Щоденники
                    </a>
                    <a href="<%= path %>/journals/edit?id=<%= journal.getId() %>" class="button">
                        Редагувати
                    </a>
                    <form action="<%= path %>/journals/delete" method="post">
                        <input type="hidden" name="id" value="<%= journal.getId() %>">
                        <button type="submit" class="button button-delete">Видалити</button>
                    </form>
                    <a href="<%= path %>/entries/new?journalId=<%= journal.getId() %>" class="button button-add">
                        Новий запис
                    </a>
                </div>
            </header>

            <% if (entries == null || entries.isEmpty()) { %>
            <p class="empty">
                Записів немає
            </p>
            <% } else { %>
            <div class="grid">
                <% for (Entry e : entries) { %>
                <div class="card">
                    <a href="<%= path %>/entries/view?id=<%= e.getId() %>" class="card-link">
                        <h2>
                            <%= e.getName() %>
                        </h2>
                        <time>
                            <%= e.getUpdatedAt().format(format) %>
                        </time>
                    </a>
                </div>
                <% } %>
            </div>
            <% } %>
        </div>
    </body>
</html>
