// src/main/java/com/example/soapservice/HelloEndpoint.java
package com.example.soapservice.endpoint;

import com.example.soapservice.constant.SoapConstants;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint // <-- 确保这个注解存在
public class HelloEndpoint {
    @PayloadRoot(namespace = SoapConstants.NAMESPACE_URI, localPart = "sayHelloRequest")
    @ResponsePayload // <-- 关键注解
    public SayHelloResponse sayHelloRequest(@RequestPayload SayHelloRequest request) {
        SayHelloResponse response = new SayHelloResponse();
        response.setMessage("Hello, " + request.getName() + "!");
        return response;
    }
}