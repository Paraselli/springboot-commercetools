
# Spring Boot + commercetools Enterprise Project

## Features
- Create Cart
- Add Line Item
- Create Order
- Customer Login
- Error Handling
- Swagger
- Docker
- AWS Ready

## Run
mvn clean package
docker build -t commercetools-app .
docker run -p 8080:8080 commercetools-app
