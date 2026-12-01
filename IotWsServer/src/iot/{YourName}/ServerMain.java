package iot.{YourName};

import javax.xml.ws.Endpoint;

/**
 * 服务启动类：用 JDK 8 自带的 JAX-WS 端点把服务发布到 8080 端口。
 * 运行后浏览器访问 http://localhost:8080/iot?wsdl 即可看到 WSDL 契约。
 */
public class ServerMain {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" 大棚环境数据 WebService 服务端 (JAX-WS / JDK 8)");
        System.out.println(" 姓名全拼: {YourName}   包名: iot.{YourName}");
        System.out.println("==============================================");
        Endpoint.publish("http://localhost:8080/iot", new IoTDataServiceImpl());
        System.out.println("服务已启动: http://localhost:8080/iot?wsdl");
        System.out.println("等待客户端调用（保持本窗口运行）...");
    }
}