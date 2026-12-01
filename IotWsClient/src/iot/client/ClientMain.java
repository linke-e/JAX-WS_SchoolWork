package iot.client;

// 下面两个类不是手写的：由 wsimport 依据 http://localhost:8080/iot?wsdl 自动生成。
import iot.{YourName}.IoTDataService;
import iot.{YourName}.IoTDataServiceImplService;

/**
 * 客户端调用入口：语句与调用本地方法完全一样，实际执行发生在服务端进程里。
 */
public class ClientMain {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" 大棚环境数据 WebService 客户端 (wsimport 生成代码)");
        System.out.println(" 姓名全拼: {YourName}   包名: iot.client");
        System.out.println(" 服务契约: http://localhost:8080/iot?wsdl");
        System.out.println("==============================================");

        IoTDataServiceImplService service = new IoTDataServiceImplService();
        IoTDataService port = service.getIoTDataServiceImplPort();

        System.out.println("1) 上报 GH-01: " + port.reportData("GH-01", 25.5, 62.0));
        System.out.println("2) 上报 GH-02: " + port.reportData("GH-02", 28.3, 55.4));
        System.out.println("3) 设备列表: " + port.listDevices());
        System.out.println("4) 查询 GH-01: " + port.queryDevice("GH-01"));
        System.out.println("5) 查询 GH-99: " + port.queryDevice("GH-99"));
        System.out.println("6) 报警 GH-01(阈值25.0): " + port.getAlarm("GH-01", 25.0));
        System.out.println("7) 报警 GH-02(阈值25.0): " + port.getAlarm("GH-02", 25.0));
        System.out.println("8) 报警 GH-99(阈值25.0): " + port.getAlarm("GH-99", 25.0));
    }
}