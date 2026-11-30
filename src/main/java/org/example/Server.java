package org.example;

import org.example.model.request.Request;
import org.example.model.response.Response;
import org.example.model.response.ResponseHead;

import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import static org.example.util.DateTimeUtil.RFC_1123_DATE_TIME_FORMATTER;
import static org.example.util.ResponseUtil.getBasicHeaders;

public class Server {
//    private ReaderWriter readerWriter;
//    public Server(ReaderWriter readerWriter) {
//        this.readerWriter = readerWriter;
//    }

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("");

    public Response respond(Request request) {
        //todo: improve logic
        String body = "Yo";
        if(request.getHead()==null) return null;
        Map<String,String> headers = getBasicHeaders(body);
        ResponseHead responseHead = new ResponseHead("HTTP/1.1",headers,200);
        return new Response(responseHead,body);
    }
}
