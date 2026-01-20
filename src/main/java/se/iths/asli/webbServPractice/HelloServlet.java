package se.iths.asli.webbServPractice;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.IOException;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    private final TemplateEngine templateEngine = ConfigThymeLeaf.templateEngine();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String path = req.getPathInfo();
        //kolla om värdet finns och ta bort / från värdet
        String name = (path != null && path.length() > 1)
                ? path.substring(1)
                : "you. There is no path"; // changed from Coding Trial to test

        // Skapa thymeleaf context
        Context context = new Context();
        context.setVariable("name", name);

        //tala om att jag skickar in HTML
        resp.setContentType("text/html;charset=UTF-8");

        templateEngine.process("hello", context, resp.getWriter());

        /*skriv ut värdet via servlet
        resp.getWriter().println("Hej " + name);*/
    }
}
