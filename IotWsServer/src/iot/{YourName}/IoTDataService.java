package iot.{YourName};

import javax.jws.WebMethod;
import javax.jws.WebService;

/**
 * 大棚环境数据服务接口（服务契约的服务端定义）。
 * 把 {YourName} 替换成本人姓名全拼（小写）后，包名即变为 iot.zhangsan 这样的形式，
 * WSDL 的 targetNamespace 随之变为 http://zhangsan.iot/。
 */
@WebService
public interface IoTDataService {

    /** 环境数据上报：设备号 + 温度 + 湿度 */
    @WebMethod
    String reportData(String deviceId, double temperature, double humidity);

    /** 按设备号查询最近一次上报的数据 */
    @WebMethod
    String queryDevice(String deviceId);

    /** 列出所有已上报数据的设备 */
    @WebMethod
    String listDevices();

    /** 选做：温度超过阈值时返回报警文字 */
    @WebMethod
    String getAlarm(String deviceId, double threshold);
}