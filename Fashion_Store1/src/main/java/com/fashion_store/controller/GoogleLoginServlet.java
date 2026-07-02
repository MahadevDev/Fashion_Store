package com.fashion_store.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/google-login")
public class GoogleLoginServlet extends HttpServlet {

    private static final String CLIENT_ID =
            "396807632629-rlq975lc02k7qfdfh65dhqdl0eij8ali.apps.googleusercontent.com";

    private static final String REDIRECT_URI =
            "http://localhost:8081/Fashion_Store1/google-callback";

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String url =
                "https://accounts.google.com/o/oauth2/v2/auth"
                        + "?client_id=" + CLIENT_ID
                        + "&redirect_uri=" + URLEncoder.encode(REDIRECT_URI, StandardCharsets.UTF_8)
                        + "&response_type=code"
                        + "&scope=" + URLEncoder.encode("openid email profile", StandardCharsets.UTF_8);

        response.sendRedirect(url);
    }
}