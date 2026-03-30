
FROM openjdk:17
COPY target/commercetools-enterprise.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
