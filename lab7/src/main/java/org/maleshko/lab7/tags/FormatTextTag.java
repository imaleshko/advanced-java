package org.maleshko.lab7.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.JspFragment;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import java.io.IOException;
import java.io.StringWriter;

public class FormatTextTag extends SimpleTagSupport {
    private String prefix = "";
    private String suffix = "";

    public void setPrefix(String prefix) {
        this.prefix = (prefix != null) ? prefix : "";
    }

    public void setSuffix(String suffix) {
        this.suffix = (suffix != null) ? suffix : "";
    }

    @Override
    public void doTag() throws JspException, IOException {
        JspFragment body = getJspBody();
        if (body == null) {
            return;
        }

        StringWriter writer = new StringWriter();
        body.invoke(writer);
        String rawText = writer.toString().trim();

        if (rawText.isEmpty()) {
            return;
        }

        String safePrefix = escapeHtml(prefix);
        String safeSuffix = escapeHtml(suffix);
        JspWriter out = getJspContext().getOut();

        String[] lines = rawText.split("\\R");
        out.print("<div class=\"formatted-result\">");
        boolean first = true;
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (!first) {
                out.print("<br/>");
            }
            out.print(safePrefix + escapeHtml(trimmed) + safeSuffix);
            first = false;
        }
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
