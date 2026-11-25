<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="my" uri="/WEB-INF/my.tld" %>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <title>Користувач і роль</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
    </head>
    <body>
        <my:header title="Інформація про користувача"/>

        <main class="container">
            <div class="card">
                <form method="post" action="user.jsp" class="form-grid">
                    <div class="form-row">
                        <label>
                            <span>Ім'я користувача</span>
                            <input type="text" name="username" required
                                    value="${!empty param.username ? param.username : 'Іван Малешко'}">
                        </label>

                        <label>
                            <span>Роль</span>
                            <select name="role" required>
                                <option value="ADMIN" ${param.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
                                <option value="USER" ${param.role == 'USER' ? 'selected' : ''}>USER</option>
                                <option value="GUEST" ${param.role == 'GUEST' ? 'selected' : ''}>GUEST</option>
                            </select>
                        </label>
                    </div>

                    <button type="submit">Показати картку</button>
                </form>
            </div>

            <div class="card">
                <h2>Результат роботи тегу</h2>
                <my:userBadge username="${param.username}" role="${param.role}"/>
            </div>
        </main>
    </body>
</html>
