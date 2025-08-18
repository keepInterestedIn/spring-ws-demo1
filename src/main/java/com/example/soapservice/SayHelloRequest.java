// src/main/java/com/example/soapservice/SayHelloRequest.java
package com.example.soapservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "sayHelloRequest", namespace = "http://example.com/soapservice", propOrder = {
        "name"
})
@XmlRootElement(name = "sayHelloRequest", namespace = "http://example.com/soapservice")
public class SayHelloRequest {

    @XmlElement(required = true)
    protected String name;

    public String getName() {
        return name;
    }

    public void setName(String value) {
        this.name = value;
    }
}