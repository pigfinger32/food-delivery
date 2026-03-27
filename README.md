# 

## Model
www.msaez.io/#/124602199/storming/03ef82587262392ae155d6dc8b11d1e6

## Before Running Services
### Make sure there is a Kafka server running
```
cd kafka
docker-compose up
```
- Check the Kafka messages:
```
cd infra
docker-compose exec -it kafka /bin/bash
cd /bin
./kafka-console-consumer --bootstrap-server localhost:9092 --topic
```

## Run the backend micro-services
See the README.md files inside the each microservices directory:

- DeliveryManagement
- OrderManagement
- StoreCookingManagement
- OrderQuery
- ui


## Run API Gateway (Spring Gateway)
```
cd gateway
mvn spring-boot:run
```

## Test by API
- DeliveryManagement
```
 http :8088/deliveries deliveryId="deliveryId"riderId="riderId"startedAt="startedAt"completedAt="completedAt"createdAt="createdAt"updatedAt="updatedAt"
 http :8088/riderAssignments assignmentId="assignmentId"assignedAt="assignedAt"
```
- OrderManagement
```
 http :8088/orders orderId="orderId"customerId="customerId"createdAt="createdAt"updatedAt="updatedAt"paymentId="paymentId"paymentStatus="paymentStatus"totalAmount="totalAmount"cancelReason="cancelReason"
 http :8088/orderStatusHistories historyId="historyId"changedAt="changedAt"changeReason="changeReason"
```
- StoreCookingManagement
```
 http :8088/cookingOrders cookingOrderId="cookingOrderId"storeId="storeId"acceptedAt="acceptedAt"paymentStatus="paymentStatus"createdAt="createdAt"updatedAt="updatedAt"
 http :8088/cookingProcesses cookingProcessId="cookingProcessId"startedAt="startedAt"finishedAt="finishedAt"storeOwnerId="storeOwnerId"deliveryCalled="deliveryCalled"deliveryCalledAt="deliveryCalledAt"createdAt="createdAt"updatedAt="updatedAt"
```
- OrderQuery
```
 http :8088/orderViews customerId="customerId"orderCreatedAt="orderCreatedAt"orderCancelledAt="orderCancelledAt"orderCompletedAt="orderCompletedAt"
 http :8088/paymentViews paymentId="paymentId"paymentApprovedAt="paymentApprovedAt"paymentRefundedAt="paymentRefundedAt"paymentAmount="paymentAmount"
 http :8088/cookingViews orderId="orderId"cookingStartedAt="cookingStartedAt"cookingFinishedAt="cookingFinishedAt"
 http :8088/deliveryViews orderId="orderId"riderId="riderId"deliveryStartedAt="deliveryStartedAt"deliveryCompletedAt="deliveryCompletedAt"
```
- ui
```
```


## Run the frontend
```
cd frontend
npm i
npm run serve
```

## Test by UI
Open a browser to localhost:8088

## Required Utilities

- httpie (alternative for curl / POSTMAN) and network utils
```
sudo apt-get update
sudo apt-get install net-tools
sudo apt install iputils-ping
pip install httpie
```

- kubernetes utilities (kubectl)
```
curl -LO "https://dl.k8s.io/release/$(curl -L -s https://dl.k8s.io/release/stable.txt)/bin/linux/amd64/kubectl"
sudo install -o root -g root -m 0755 kubectl /usr/local/bin/kubectl
```

- aws cli (aws)
```
curl "https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip" -o "awscliv2.zip"
unzip awscliv2.zip
sudo ./aws/install
```

- eksctl 
```
curl --silent --location "https://github.com/weaveworks/eksctl/releases/latest/download/eksctl_$(uname -s)_amd64.tar.gz" | tar xz -C /tmp
sudo mv /tmp/eksctl /usr/local/bin
```
