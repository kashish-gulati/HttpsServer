package org.example.exception;

import org.example.model.response.Response;

public abstract class HttpException extends Exception {
    public abstract Response getErrorResponse();
}
