package org.maleshko.lab7.tags;

import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import java.io.IOException;

public class UserBadgeTag extends SimpleTagSupport {

    private String username = "";
    private String role = "";

    public void setUsername(String username) {
        this.username = (username != null) ? username.trim() : "";
    }

    public void setRole(String role) {
        this.role = (role != null) ? role : "";
    }

    @Override
    public void doTag() throws IOException {
        if (username.isEmpty() || role.isEmpty()) {
            return;
        }

        String badgeClass = "";
        String roleLabel = "";

        switch (role) {
            case "ADMIN" -> {
                badgeClass = "role-admin";
                roleLabel = "Адміністратор";
            }
            case "USER" -> {
                badgeClass = "role-user";
                roleLabel = "Користувач";
            }
            case "GUEST" -> {
                badgeClass = "role-guest";
                roleLabel = "Гість";
            }
        }

        JspWriter out = getJspContext().getOut();
        out.print("<div class=\"user-badge\">");
        out.print("<strong class=\"user-name\">" + escapeHtml(username) + "</strong>");
        out.print("<span class=\"role-pill " + badgeClass + "\">" + roleLabel + "</span>");
        out.print("</div>");
    }

    private String escapeHtml(String input) {
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
