# 云端 PID 电机控制监控平台

这是一个用于电机 PID 控制实验的云端监控网页。下位机或采集程序把实时转速和 PID 输出上传到 Spring Boot 后端，前端网页以示波器风格显示实际转速、目标转速、误差和控制量。

## 功能

- 实时显示当前转速、目标转速、误差、控制量 U
- 示波器风格多通道曲线
- 曲线暂停、继续、清屏、缩放
- 可配置后端 API 地址，方便在本机或云主机切换
- 可在网页设置目标转速
- 超过 3 秒未收到下位机数据时自动显示离线

## 项目结构

```text
fronted/
  index.html                 # 前端监控页面
backend/pid-server/
  src/main/java/...          # Spring Boot 后端接口
```

## 后端接口

```http
GET /api/data
```

返回当前监控数据。

```http
POST /uploadSpeed
Content-Type: application/json

{
  "speed": 1200,
  "pid": 36.5
}
```

下位机上传实时转速和 PID 输出。

```http
POST /api/target
Content-Type: application/json

{
  "target": 1500
}
```

网页设置目标转速。

## 本地运行

需要安装 JDK 17 或更高版本。

```powershell
cd backend\pid-server
.\mvnw.cmd spring-boot:run
```

后端启动后，直接用浏览器打开：

```text
fronted/index.html
```

如果后端在云主机上运行，在网页右侧“后端 API 地址”里填入类似：

```text
http://你的云主机IP:8080
```
