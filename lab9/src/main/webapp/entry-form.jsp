<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.maleshko.lab9.entity.Entry" %>
<%
    Entry entry = (Entry) request.getAttribute("entry");
    Long journalId = (Long) request.getAttribute("journalId");
    String error = (String) request.getAttribute("error");
    String path = request.getContextPath();
    boolean isEdit = entry != null;
%>
<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title><%= isEdit ? "Редагувати запис" : "Новий запис" %>
        </title>
        <link rel="stylesheet" href="<%= path %>/style.css">
    </head>
    <body>
        <div class="container">
            <header class="header">
                <h1><%= isEdit ? "Редагувати запис" : "Новий запис" %>
                </h1>
                <a href="<%= path %>/entries?journalId=<%= journalId %>" class="button">
                    Назад
                </a>
            </header>

            <% if (error != null) { %>
            <p class="error">
                <%= error %>
            </p>
            <% } %>

            <form action="<%= path %><%= isEdit ? "/entries/edit" : "/entries/new" %>" method="post"
                    class="form form-wide">
                <input type="hidden" name="journalId" value="<%= journalId %>">
                <% if (isEdit) { %>
                <input type="hidden" name="id" value="<%= entry.getId() %>">
                <% } %>

                <div class="field">
                    <label for="name">Заголовок</label>
                    <input type="text" id="name" name="name" maxlength="255"
                            value="<%= isEdit ? entry.getName() : "" %>" required>
                </div>

                <div class="field">
                    <label for="content">Текст</label>
                    <textarea id="content" name="content" rows="12"
                            required><%= isEdit ? entry.getContent() : "" %></textarea>
                </div>

                <div class="form-actions">
                    <button type="submit" class="button button-add">
                        <%= isEdit ? "Зберегти" : "Створити" %>
                    </button>
                    <a href="<%= path %>/entries?journalId=<%= journalId %>" class="button">
                        Скасувати
                    </a>
                </div>
            </form>
        </div>
    </body>
</html>
