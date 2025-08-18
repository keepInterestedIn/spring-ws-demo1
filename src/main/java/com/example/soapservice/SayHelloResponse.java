// src/main/java/com/example/soapservice/SayHelloResponse.java
package com.example.soapservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sayHelloResponse", namespace = "http://example.com/soapservice" , propOrder = {
        "message"
})
@XmlRootElement(name = "sayHelloResponse", namespace = "http://example.com/soapservice")
public class SayHelloResponse {

    @XmlElement(required = true)
    protected String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String value) {
        this.message = value;
    }
}