<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="my" uri="/WEB-INF/my.tld" %>

<!DOCTYPE html>
<html lang="uk">
    <head>
        <meta charset="UTF-8">
        <title>Підсвітка слів</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
    </head>
    <body>
        <my:header title="Підсвітка слів у тексті"/>

        <main class="container">
            <div class="card">
                <form method="post" action="highlight.jsp" class="form-grid">
                    <label>
                        <span>Текст для пошуку</span>
                        <textarea name="text" rows="5"
                                required>${param.text != null ? param.text : 'Лабораторна робота 7 JSP та Custom tags.&#10;Мета: опанувати проєктування та використання custom tags.'}</textarea>
                    </label>

                    <label>
                        <span>Слова для підсвітки (через кому)</span>
                        <input type="text" name="words"
                                value="${param.words != null ? param.words : 'Лабораторна робота, Мета'}">
                    </label>

                    <button type="submit">Підсвітити</button>
                </form>
            </div>

            <div class="card">
                <h2>Результат роботи тегу</h2>
                <my:highlight words="${param.words}">${param.text}</my:highlight>
            </div>
        </main>
    </body>
</html>
