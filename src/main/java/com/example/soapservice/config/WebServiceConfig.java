// src/main/java/com/example/soapservice/WebServiceConfig.java
package com.example.soapservice.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.soap.SoapMessageFactory;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.SimpleWsdl11Definition;
import org.springframework.ws.wsdl.wsdl11.Wsdl11Definition;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {
    /**
     * 配置并注册MessageDispatcherServlet用于处理Web Service请求
     *
     * @param applicationContext Spring应用上下文
     * @return 配置好的ServletRegistrationBean实例
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        // 开启动态将 WSDL 中 address 替换成客户端访问的地址
        servlet.setTransformWsdlLocations(true);
        ServletRegistrationBean<MessageDispatcherServlet> registrationBean = new ServletRegistrationBean<>(servlet, "/ws/*");
        // 服务启动时立刻加载，而不是第一次请求时才加载
        registrationBean.setLoadOnStartup(1);
        return registrationBean;
    }

    /**
     * 创建并配置一个用于提供静态 WSDL 文档的 Bean。
     * 该 Bean 使得客户端能够通过访问 /ws/helloService.wsdl 来获取服务描述。
     *
     * @return 配置好的 Wsdl11Definition 实例，用于提供静态 WSDL 文件
     */
    @Bean(name = "helloService")
    public Wsdl11Definition defaultWsdl11Definition() {
        SimpleWsdl11Definition wsdl11Definition = new SimpleWsdl11Definition();
        wsdl11Definition.setWsdl(new ClassPathResource("/wsdl/hello.wsdl"));
        return wsdl11Definition;
    }

    /**
     * 创建并配置一个自定义 SoapMessageFactory 实例，用于同时处理 SOAP 1.1 和 SOAP 1.2 两种协议消息。
     *
     * @return 配置好的 SoapMessageFactory 实例
     */
    @Bean
    public SoapMessageFactory messageFactory() {
        return new SaajSoapMessageFactory(new SoapMessageFactoryOyImpl());
    }
}