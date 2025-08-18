package com.example.soapservice;

import com.sun.xml.messaging.saaj.soap.MessageFactoryImpl;
import org.springframework.ws.transport.TransportConstants;

import javax.xml.soap.*;
import java.io.IOException;
import java.io.InputStream;

public class SoapMessageFactoryOyImpl extends MessageFactoryImpl {
    private ThreadLocal<String> protocol = new ThreadLocal<>();

    public SoapMessageFactoryOyImpl() {
        this.protocol.set(SOAPConstants.SOAP_1_1_PROTOCOL);
    }

    @Override
    public SOAPMessage createMessage() throws SOAPException {
        return super.createMessage(this.protocol.get());
    }

    @Override
    public SOAPMessage createMessage(MimeHeaders headers, InputStream in) throws IOException, SOAPException {
        // 用于处理不同的 SOAP 版本
        String[] contentTypes = headers.getHeader(TransportConstants.HEADER_CONTENT_TYPE);
        if (contentTypes == null || contentTypes.length < 1) {
            throw new SOAPException("Content-Type header missing");
        }
        String contentType = contentTypes[0];
        if (contentType.startsWith(SOAPConstants.SOAP_1_1_CONTENT_TYPE)) {
            this.protocol.set(SOAPConstants.SOAP_1_1_PROTOCOL);
        } else if (contentType.startsWith(SOAPConstants.SOAP_1_2_CONTENT_TYPE)) {
            this.protocol.set(SOAPConstants.SOAP_1_2_PROTOCOL);
        } else {
            throw new SOAPException("Unrecognized Content-Type header: " + contentType);
        }

        // Then, just call the super's method
        return super.createMessage(headers, in);
    }
}
