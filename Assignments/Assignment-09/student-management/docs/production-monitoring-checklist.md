# Production Monitoring Checklist

Use this checklist during routine monitoring of the Student Management application.

## 1. Availability
- [ ] Confirm the application process is running.
- [ ] Check `GET /actuator/health` and confirm the status is `UP`.
- [ ] Monitor uptime and availability over the agreed service window.
- [ ] Confirm the application can connect to its database.
- [ ] Alert the responsible team when the health endpoint fails or the service becomes unreachable.

## 2. Latency
- [ ] Monitor API response times, especially average and 95th-percentile latency.
- [ ] Track slow requests and investigate endpoints whose response time exceeds the service target.
- [ ] Compare latency over time to identify performance degradation.
- [ ] Review database query and connection-pool latency when requests become slow.

## 3. Errors
- [ ] Monitor HTTP 5xx responses and unexpected application exceptions.
- [ ] Track HTTP 4xx responses separately so normal client mistakes are not confused with server failures.
- [ ] Review WARN and ERROR logs and group related events using the correlation ID.
- [ ] Investigate sudden increases in failed requests.
- [ ] Confirm logs do not contain passwords, access tokens, API keys, or unnecessary personal information.

## 4. Resource usage
- [ ] Monitor JVM heap and non-heap memory usage.
- [ ] Monitor CPU utilization and thread activity.
- [ ] Monitor disk capacity and application log growth.
- [ ] Monitor database connection-pool usage.
- [ ] Investigate sustained high resource use before it affects availability or latency.

## Useful endpoints
- `GET /actuator/health` - application health status.
- `GET /actuator/info` - application information.
- `GET /actuator/metrics` - available application and JVM metrics.

Operational note: Protect Actuator endpoints in production with network restrictions and authentication.
Expose only the endpoints required by the operations team. Configure alert thresholds based on the deployment environment and service objectives.
