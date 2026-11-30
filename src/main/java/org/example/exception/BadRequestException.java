package org.example.exception;

import org.example.model.response.Response;
import org.example.model.response.ResponseHead;

import static org.example.util.ResponseUtil.getBasicHeaders;

public class BadRequestException extends HttpException {
    @Override
    public Response getErrorResponse() {
        return new Response(new ResponseHead("HTTP/1.1",getBasicHeaders(),400));
    }
}
