package org.example.exception;

import org.example.model.response.Response;
import org.example.model.response.ResponseHead;

import java.util.Map;

import static org.example.util.ResponseUtil.getBasicHeaders;

public class ResourceNotFoundException extends HttpException {
    @Override
    public Response getErrorResponse() {
        return new Response(new ResponseHead("HTTP/1.1", getBasicHeaders(), 404));
    }
}
