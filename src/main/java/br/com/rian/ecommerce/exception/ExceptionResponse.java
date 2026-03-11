package br.com.rian.ecommerce.exception;

import java.util.Date;

public record ExceptionResponse(Date timeStamp, String message, String details) {}
