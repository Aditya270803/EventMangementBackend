# API Gateway Debugging Guide

If the API Gateway is not working, please check the following:

## 1. Verify Service Status via Eureka
1.  Open your browser to `http://localhost:8761`.
2.  You should see the **Eureka Dashboard**.
3.  Look for **Instances currently registered with Eureka**.
4.  You MUST see:
    *   `API-GATEWAY`
    *   `USER-SERVICE`
    *   `EVENT-SERVICE`
    *   `BOOKING-SERVICE`
    
    > **If ANY of these are missing**, that service is not running or not connected to Eureka. Restart that specific service.

## 2. Check Console Logs
Look at the terminal where you are running `api-gateway`.
*   Do you see `Started ApiGatewayApplication in ... seconds`?
*   Do you see errors like `Connection refused` (meaning it can't find Eureka)?
*   Do you see `DiscoveryClient_API-GATEWAY/... - registration status: 204`? (This means it registered successfully).

## 3. Fallback Configuration (Direct connection)
If Eureka/LoadBalancer (`lb://`) is causing issues, you can try connecting directly to the services by hardcoding the URLs.

**Edit** `Event management/api-gateway/src/main/resources/application.properties`:

Replace the `lb://` lines with direct `http://` URLs:

```properties
# User Service
spring.cloud.gateway.routes[0].id=user-service
spring.cloud.gateway.routes[0].uri=http://localhost:8081
# ... predicates and filters remain the same ...

# Event Service
spring.cloud.gateway.routes[1].id=event-service
spring.cloud.gateway.routes[1].uri=http://localhost:8082
# ... predicates and filters remain the same ...

# Booking Service
spring.cloud.gateway.routes[2].id=booking-service
spring.cloud.gateway.routes[2].uri=http://localhost:8083
# ... predicates and filters remain the same ...
```
*(Make sure to match the ports 8081, 8082, 8083 to whatever your services are actually running on!)*

## 4. Test with Curl or Postman
Try to hit the gateway directly to see if it forwards:
`curl http://localhost:8080/api/users`
If this works but the frontend fails, it is definitely a CORS issue or Frontend config issue.
