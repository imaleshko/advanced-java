<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab9.entity.Journal" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    List<Journal> journals = (List<Journal>) request.getAttribute("journals");
    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    String path = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Щоденники</title>
        <link rel="stylesheet" href="<%= path %>/style.css">
    </head>
    <body>
        <div class="container">
            <header class="header">
                <h1>
                    Щоденники
                </h1>
                <a href="<%= path %>/journals/new" class="button button-add">
                    Новий щоденник
                </a>
            </header>

            <% if (journals == null || journals.isEmpty()) { %>
            <p class="empty">
                Щоденників немає
            </p>
            <% } else { %>
            <div class="grid">
                <% for (Journal j : journals) { %>
                <div class="card">
                    <a href="<%= path %>/entries?journalId=<%= j.getId() %>" class="card-link">
                        <h2><%= j.getName() %>
                        </h2>
                        <time>Оновлено: <%= j.getUpdatedAt().format(format) %>
                        </time>
                    </a>
                </div>
                <% } %>
            </div>
            <% } %>
        </div>
    </body>
</html>
