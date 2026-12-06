package org.utsav.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;

@WebServlet("/get")
public class GetServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        response.setStatus(200);
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();


        String html = """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Welcome</title>
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <style>
                    * {
                        margin: 0;
                        padding: 0;
                        box-sizing: border-box;
                    }
        
                    body {
                        height: 100vh;
                        display: flex;
                        justify-content: center;
                        align-items: center;
                        font-family: 'Segoe UI', sans-serif;
                        background: linear-gradient(135deg, #667eea, #764ba2);
                        color: white;
                    }
        
                    .card {
                        text-align: center;
                        padding: 60px 80px;
                        border-radius: 24px;
                        background: rgba(255, 255, 255, 0.15);
                        backdrop-filter: blur(15px);
                        border: 1px solid rgba(255, 255, 255, 0.25);
                        box-shadow: 0 20px 50px rgba(0, 0, 0, 0.2);
                    }
        
                    h1 {
                        font-size: 42px;
                        margin-bottom: 15px;
                    }
        
                    p {
                        font-size: 17px;
                        opacity: 0.85;
                    }
        
                    .emoji {
                        font-size: 55px;
                        margin-bottom: 20px;
                    }
                </style>
            </head>
        
            <body>
                <div class="card">
                    <div class="emoji">✨</div>
                    <h1>%s</h1>
                    <p>Make today amazing. You've got this!</p>
                </div>
            </body>
            </html>
            """.formatted(getGreetStatus());

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().write(html);

        out.write(html);
    }

    private String getGreetStatus() {

        LocalTime currTime = LocalTime.now();

        if (currTime.isBefore(LocalTime.NOON)) {
            return "Good Morning";
        }
        else if (currTime.isBefore(LocalTime.of(17, 0))) {
            return "Good Afternoon";
        }
        else {
            return "Good Evening";
        }
    }
}
