package iot.{YourName};

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.jws.WebService;

/**
 * 服务实现类：endpointInterface 指向真正的契约接口，实现与契约分离。
 * 数据只放在内存里（LinkedHashMap），不涉及数据库与硬件。
 */
@WebService(endpointInterface = "iot.{YourName}.IoTDataService")
public class IoTDataServiceImpl implements IoTDataService {

    /** 一次上报的读数 */
    private static class Reading {
        final double temperature;
        final double humidity;
        final String time;

        Reading(double temperature, double humidity, String time) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.time = time;
        }

        String describe() {
            return "温度=" + temperature + "℃, 湿度=" + humidity + "% (上报时间 " + time + ")";
        }
    }

    /** 设备号 -> 最近一次上报的读数 */
    private final Map<String, Reading> deviceData = new LinkedHashMap<String, Reading>();

    private static String now() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    @Override
    public String reportData(String deviceId, double temperature, double humidity) {
        if (deviceId == null || deviceId.trim().isEmpty()) {
            return "FAIL: deviceId 不能为空";
        }
        Reading reading = new Reading(temperature, humidity, now());
        deviceData.put(deviceId, reading);
        System.out.println("[服务端] 收到上报: " + deviceId + " -> " + reading.describe());
        return "OK: " + deviceId + " 上报成功";
    }

    @Override
    public String queryDevice(String deviceId) {
        Reading reading = deviceData.get(deviceId);
        System.out.println("[服务端] 收到查询: " + deviceId + " -> " + (reading == null ? "无数据" : reading.describe()));
        return reading == null ? "NOT_FOUND: 没有该设备的数据" : deviceId + " -> " + reading.describe();
    }

    @Override
    public String listDevices() {
        String result = deviceData.isEmpty() ? "当前没有设备上报数据" : String.join(",", deviceData.keySet());
        System.out.println("[服务端] 收到列表请求 -> " + result);
        return result;
    }

    @Override
    public String getAlarm(String deviceId, double threshold) {
        Reading reading = deviceData.get(deviceId);
        if (reading == null) {
            System.out.println("[服务端] 收到报警查询: " + deviceId + " -> 无数据");
            return "NOT_FOUND: 没有该设备的数据";
        }
        boolean alarm = reading.temperature > threshold;
        String result = alarm
                ? "ALARM: " + deviceId + " 温度 " + reading.temperature + "℃ 超过阈值 " + threshold + "℃"
                : "NORMAL: " + deviceId + " 温度 " + reading.temperature + "℃ 未超过阈值 " + threshold + "℃";
        System.out.println("[服务端] 收到报警查询: " + deviceId + " 阈值=" + threshold + " -> " + result);
        return result;
    }
}