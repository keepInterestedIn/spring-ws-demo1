package com.example.soapservice.endpoint;

import com.example.soapservice.constant.SoapConstants;
import lombok.Data;

import javax.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
@XmlRootElement(name = "SayHelloResponse", namespace = SoapConstants.NAMESPACE_URI)
@Data
public class SayHelloResponse {
    @XmlElement(required = true)
    protected String message;
}