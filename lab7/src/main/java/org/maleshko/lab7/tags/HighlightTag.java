package org.maleshko.lab7.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.JspFragment;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class HighlightTag extends SimpleTagSupport {
    private String words = "";

    public void setWords(String words) {
        this.words = (words != null) ? words : "";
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

        String safeText = escapeHtml(rawText).replaceAll("\\R", "<br/>");
        JspWriter out = getJspContext().getOut();

        out.print("<div class=\"highlight-result\">");
        if (words.isEmpty()) {
            out.print(safeText);
        } else {
            String patternString = Arrays.stream(words.split(","))
                    .map(String::trim)
                    .filter(w -> !w.isBlank())
                    .map(this::escapeHtml)
                    .distinct()
                    .sorted(Comparator.comparingInt(String::length).reversed())
                    .map(Pattern::quote)
                    .collect(Collectors.joining("|"));

            if (patternString.isEmpty()) {
                out.print(safeText);
            } else {
                Pattern pattern = Pattern.compile(patternString);
                Matcher matcher = pattern.matcher(safeText);
                out.print(matcher.replaceAll(m -> "<mark>" + Matcher.quoteReplacement(m.group()) + "</mark>"));
            }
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
