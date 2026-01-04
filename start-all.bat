@echo off
echo Starting Multisense Microservices...

echo Starting Discovery Service (Eureka)...
start "Discovery Service" cmd /k "cd discovery-service && mvn spring-boot:run"

echo Waiting 15 seconds for Eureka to initialize...
timeout /t 15

echo Starting Core Services...
start "Device Service" cmd /k "cd device-service && mvn spring-boot:run"
start "User Service" cmd /k "cd user-service && mvn spring-boot:run"
start "Data Service" cmd /k "cd data-service && mvn spring-boot:run"

echo Waiting 10 seconds for Services to register...
timeout /t 10

echo Starting API Gateway...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo Starting Frontend...
start "Frontend" cmd /k "cd multisense-ui && npm start"

echo All services launched! 
echo Access the app at http://localhost:4200 (Direct) or http://localhost:8080 (Gateway)
pause
