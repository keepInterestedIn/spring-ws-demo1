package com.example.soapservice.config;

import com.sun.xml.messaging.saaj.soap.MessageFactoryImpl;
import org.springframework.ws.transport.TransportConstants;

import javax.xml.soap.*;
import java.io.IOException;
import java.io.InputStream;

/**
 * 自定义 SoapMessageFactory 处理 SOAP 1.1 和 SOAP 1.2 的兼容问题
 */
public class SoapMessageFactoryOyImpl extends MessageFactoryImpl {
    private final ThreadLocal<String> protocol = new ThreadLocal<>();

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
        if (null == contentTypes || contentTypes.length < 1) {
            throw new SOAPException("Content-Type 请求头丢失！");
        }
        String contentType = contentTypes[0];
        // 根据不同的请求头，设置不同的 SOAP 版本
        if (contentType.startsWith(SOAPConstants.SOAP_1_1_CONTENT_TYPE)) {
            this.protocol.set(SOAPConstants.SOAP_1_1_PROTOCOL);
        } else if (contentType.startsWith(SOAPConstants.SOAP_1_2_CONTENT_TYPE)) {
            this.protocol.set(SOAPConstants.SOAP_1_2_PROTOCOL);
        } else {
            throw new SOAPException("无法识别 Content-Type：" + contentType);
        }
        // 调用父类方法继续往下走
        return super.createMessage(headers, in);
    }
}
