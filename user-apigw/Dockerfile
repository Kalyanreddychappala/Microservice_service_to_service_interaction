FROM openjdk:17

WORKDIR /app/apigw/

COPY  target/user-apigw*.jar /app/apigw/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]