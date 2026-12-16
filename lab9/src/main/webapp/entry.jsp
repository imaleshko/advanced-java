<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab9.entity.Entry" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    Entry entry = (Entry) request.getAttribute("entry");
    Long journalId = (Long) request.getAttribute("journalId");
    DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    String path = request.getContextPath();
%>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title><%= entry.getName() %>
        </title>
        <link rel="stylesheet" href="<%= path %>/style.css">
    </head>
    <body>
        <div class="container">
            <header class="header">
                <h1><%= entry.getName() %>
                </h1>
                <div class="header-actions">
                    <a href="<%= path %>/entries?journalId=<%= journalId %>" class="button">До записів</a>
                    <a href="<%= path %>/entries/edit?id=<%= entry.getId() %>" class="button">Редагувати</a>
                    <form action="<%= path %>/entries/delete" method="post">
                        <input type="hidden" name="id" value="<%= entry.getId() %>">
                        <input type="hidden" name="journalId" value="<%= journalId %>">
                        <button type="submit" class="button button-delete">Видалити</button>
                    </form>
                </div>
            </header>

            <div class="entry-view">
                <time class="entry-meta">
                    <%= entry.getUpdatedAt().format(format) %>
                </time>
                <div class="entry-content"><%= entry.getContent() %>
                </div>
            </div>
        </div>
    </body>
</html>
