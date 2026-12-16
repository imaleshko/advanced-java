<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab9.entity.Journal" %>

<%
    Journal journal = (Journal) request.getAttribute("journal");
    String error = (String) request.getAttribute("error");
    String path = request.getContextPath();
    boolean isEdit = journal != null;
    String backUrl = isEdit ? path + "/entries?journalId=" + journal.getId() : path + "/journals";
%>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title><%= isEdit ? "Редагувати щоденник" : "Новий щоденник" %>
        </title>
        <link rel="stylesheet" href="<%= path %>/style.css">
    </head>
    <body>
        <div class="container">
            <header class="header">
                <h1>
                    <%= isEdit ? "Редагувати щоденник" : "Новий щоденник" %>
                </h1>
                <a href="<%= backUrl %>" class="button">
                    Назад
                </a>
            </header>

            <% if (error != null) { %>
            <p class="error">
                <%= error %>
            </p>
            <% } %>

            <form action="<%= path %><%= isEdit ? "/journals/edit" : "/journals/new" %>" method="post" class="form">
                <% if (isEdit) { %>
                <input type="hidden" name="id" value="<%= journal.getId() %>">
                <% } %>
                <div class="field">
                    <label for="name">Назва</label>
                    <input type="text" id="name" name="name" maxlength="255"
                            value="<%= isEdit ? journal.getName() : "" %>" required>
                </div>
                <div class="form-actions">
                    <button type="submit" class="button button-add">
                        <%= isEdit ? "Зберегти" : "Створити" %>
                    </button>
                    <a href="<%= backUrl %>" class="button">
                        Скасувати
                    </a>
                </div>
            </form>
        </div>
    </body>
</html>
