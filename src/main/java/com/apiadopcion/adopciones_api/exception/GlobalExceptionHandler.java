package com.apiadopcion.adopciones_api.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final String BASE_TYPE =
            "https://apiadopcion.dev/errores/";

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, String> errores = new LinkedHashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errores.putIfAbsent(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        ProblemDetail problema = ex.getBody();
        problema.setTitle("Datos inválidos");
        problema.setDetail(
                "El request tiene " + errores.size() + " campo(s) con errores"
        );
        problema.setType(URI.create(BASE_TYPE + "datos-invalidos"));
        problema.setProperty("errores", errores);

        return handleExceptionInternal(
                ex,
                problema,
                headers,
                status,
                request
        );
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ProblemDetail manejarRecursoNoEncontrado(
            RecursoNoEncontradoException ex) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );

        problema.setTitle("Recurso no encontrado");
        problema.setType(URI.create(
                BASE_TYPE + "recurso-no-encontrado"
        ));

        return problema;
    }

    @ExceptionHandler(MascotaNoDisponibleException.class)
    public ProblemDetail manejarMascotaNoDisponible(
            MascotaNoDisponibleException ex) {

        ProblemDetail problema = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                ex.getMessage()
        );

        problema.setTitle("Mascota no disponible");
        problema.setType(URI.create(
                BASE_TYPE + "mascota-no-disponible"
        ));

        return problema;
    }
}