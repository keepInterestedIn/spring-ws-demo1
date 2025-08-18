// src/main/java/com/example/soapservice/HelloEndpoint.java
package com.example.soapservice;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint // <-- 确保这个注解存在
public class HelloEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/soapservice";

    // <-- 确保 @PayloadRoot, @RequestPayload, @ResponsePayload 都存在
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "sayHelloRequest")
    @ResponsePayload // <-- 关键注解
    public SayHelloResponse sayHello(@RequestPayload SayHelloRequest request) {
        SayHelloResponse response = new SayHelloResponse();
        response.setMessage("Hello, " + request.getName() + "!");
        return response;
    }
}