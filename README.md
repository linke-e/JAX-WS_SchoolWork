# JAX-WS 大棚环境数据 WebService 示例（JDK 8）

一个最小可跑的 SOAP WebService 示例：服务端用 JDK 8 自带的 JAX-WS 发布契约，客户端用 `wsimport`
依据 WSDL 生成调用代码，用来演示「远程调用本地方法」以及「契约驱动」和「手工拼报文」的差别。

> 课程实验项目，数据只存放在内存 `LinkedHashMap` 里，不涉及数据库与硬件。

## 使用前先做一件事：替换 `{YourName}`

代码里的 `{YourName}` 是姓名全拼占位符，出现在包名 `iot.{YourName}`、目录 `src/iot/{YourName}`、
注释和控制台输出里。**不替换无法编译**，因为 Java 标识符不允许出现 `{`。

用 VS Code 打开本仓库后：

1. `Ctrl+Shift+H` 全局替换 `{YourName}` → 你的姓名全拼（小写，例如 `zhangsan`）；
2. 在资源管理器里把两个目录改名：
   - `IotWsServer/src/iot/{YourName}` → `IotWsServer/src/iot/zhangsan`
   - `IotWsClient/src/iot/{YourName}` → `IotWsClient/src/iot/zhangsan`

或者用 PowerShell 在仓库根目录一次性完成：

```powershell
$name = "zhangsan"
Get-ChildItem -Recurse -Include *.java,*.bat,*.json | ForEach-Object {
    $text = (Get-Content -LiteralPath $_.FullName -Raw) -replace '\{YourName\}', $name
    [IO.File]::WriteAllText($_.FullName, $text, (New-Object Text.UTF8Encoding($false)))
}
foreach ($p in "IotWsServer\src\iot","IotWsClient\src\iot") {
    Rename-Item -LiteralPath "$p\{YourName}" -NewName $name
}
```

替换后包名变成 `iot.zhangsan`，WSDL 的 `targetNamespace` 也随之变成 `http://zhangsan.iot/`。

## 环境

| 项 | 要求 |
| --- | --- |
| JDK | **必须 JDK 8**（`javax.jws`、`javax.xml.ws`、`wsimport` 由 JDK 自带；JDK 11 起已移除） |
| 构建 | 无。不用 Maven / Gradle，不需要任何第三方 jar |
| IDE | 任意；已附 VS Code + Extension Pack for Java 的 `.vscode/settings.json` |
| 端口 | 8080 |

`JAVA_HOME` 需要指向 JDK 8，各脚本启动时会检查。

## 目录

```
IotWsServer/                         服务提供者
  src/iot/{YourName}/
      IoTDataService.java            接口（契约的服务端定义，@WebService）
      IoTDataServiceImpl.java        实现（endpointInterface 绑定契约，数据存内存）
      ServerMain.java                Endpoint.publish 发布服务
  build-server.bat                   编译
  run-server.bat                     发布服务，保持窗口运行
IotWsClient/                         服务请求者
  src/iot/client/ClientMain.java     手写：远端调用入口
  src/iot/{YourName}/*.java          wsimport 依 WSDL 生成，勿手工修改
  gen-client.bat                     wsimport 重新生成 + 编译
  run-client.bat                     运行客户端
```

## 运行

1. 编译服务端：`IotWsServer\build-server.bat`
2. 发布服务：`IotWsServer\run-server.bat`（**保持窗口不关**）
3. 浏览器打开 http://localhost:8080/iot?wsdl，可搜 `targetNamespace`、`portType name="IoTDataService"`
   以及四个 `<operation>`（reportData / queryDevice / listDevices / getAlarm）
4. 生成并编译客户端：`IotWsClient\gen-client.bat`（此时服务端必须在运行）
5. 运行客户端：`IotWsClient\run-client.bat`

## 接口

| 方法 | 说明 |
| --- | --- |
| `reportData(deviceId, temperature, humidity)` | 上报一条温湿度数据，覆盖该设备的旧值 |
| `queryDevice(deviceId)` | 查询某设备最近一次上报 |
| `listDevices()` | 列出已上报过数据的设备 |
| `getAlarm(deviceId, threshold)` | 温度超过阈值返回 ALARM，否则 NORMAL |

## 两个容易踩的坑

1. **契约里的参数名是 `arg0 / arg1 / arg2`。** 接口方法没写 `@WebParam(name = ...)`，JAXB 就用
   `arg0...` 当元素名。手工拼 SOAP 报文时如果按 Java 参数名（`deviceId`）写，三个参数会全部解不出来，
   服务端拿到的是 `null` 和 `0.0`，接口仍然返回 HTTP 200。
2. **参数顺序写错不会报错。** JAX-WS 解组是宽松的：温湿度写反，接口照样返回 `OK`，只是数据存错了。
   想在任何变化发生时就暴露问题，只能靠 WSDL 契约 + 重新执行 `wsimport`。

## 许可

MIT
