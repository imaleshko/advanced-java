<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="my" uri="/WEB-INF/my.tld" %>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <title>Форматування тексту</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
    </head>
    <body>
        <my:header title="Спеціальне форматування тексту"/>

        <main class="container">
            <div class="card">
                <form method="post" action="format.jsp" class="form-grid">
                    <label>
                        <span>Вхідний текст</span>
                        <textarea name="text" rows="5"
                                required>${param.text != null ? param.text : 'Перший рядок тексту&#10;Другий рядок тексту&#10;Третій рядок тексту'}</textarea>
                    </label>

                    <div class="form-row">
                        <label>
                            <span>Префікс (на початок)</span>
                            <input type="text" name="prefix" value="${param.prefix != null ? param.prefix : '- '}">
                        </label>

                        <label>
                            <span>Суфікс (у кінець)</span>
                            <input type="text" name="suffix" value="${param.suffix != null ? param.suffix : ';'}">
                        </label>
                    </div>

                    <button type="submit">Відформатувати</button>
                </form>
            </div>

            <div class="card">
                <h2>Результат роботи тегу</h2>
                <my:formatText prefix="${param.prefix}"
                        suffix="${param.suffix}">${param.text}</my:formatText>
            </div>
        </main>
    </body>
</html>
