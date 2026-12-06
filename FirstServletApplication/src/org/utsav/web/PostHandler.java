
package org.utsav.web;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.utsav.pojo.User;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

@WebServlet("/post")
public class PostHandler extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.getWriter().println("PostHandler is registered!");
    }

    public static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        User user = MAPPER.readValue(
                request.getInputStream(),
                User.class
        );

        response.setStatus(HttpServletResponse.SC_CREATED);

        MAPPER.writeValue(response.getWriter(), Map.of(
                "status", "success",
                "statusCode", HttpServletResponse.SC_CREATED,
                "receivedId", user.getId(),
                "receivedName", user.getName()
        ));
    }
}
