<%@tag description="Хедер" pageEncoding="UTF-8" %>
<%@attribute name="title" required="true" %>

<header class="site-header">
    <div class="header-inner">
        <h1>${title}</h1>
        <nav class="main-nav">
            <a href="${pageContext.request.contextPath}/format.jsp">Форматування тексту</a>
            <a href="${pageContext.request.contextPath}/highlight.jsp">Підсвітка слів</a>
            <a href="${pageContext.request.contextPath}/user.jsp">Користувач і роль</a>
        </nav>
    </div>
</header>
