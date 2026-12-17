package com.apiadopcion.adopciones_api.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ProblemDetailsSecurityHandlers
        implements AuthenticationEntryPoint, AccessDeniedHandler {

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException ex) throws IOException {

        escribirProblema(
                request,
                response,
                HttpStatus.UNAUTHORIZED,
                "No autenticado",
                "Debés enviar credenciales válidas para acceder a este recurso."
        );
    }

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException ex) throws IOException {

        escribirProblema(
                request,
                response,
                HttpStatus.FORBIDDEN,
                "Acceso denegado",
                "Estás autenticado, pero no tenés permiso para este recurso."
        );
    }

    private void escribirProblema(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpStatus status,
            String titulo,
            String detalle) throws IOException {

        response.setStatus(status.value());
        response.setContentType("application/problem+json");
        response.setCharacterEncoding("UTF-8");

        String json = """
                {
                  "type": "about:blank",
                  "title": "%s",
                  "status": %d,
                  "detail": "%s",
                  "instance": "%s"
                }
                """.formatted(
                titulo,
                status.value(),
                detalle,
                request.getRequestURI()
        );

        response.getWriter().write(json);
    }
}