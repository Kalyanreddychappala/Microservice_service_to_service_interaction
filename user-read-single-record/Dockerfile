FROM openjdk:17

WORKDIR /app/read/

COPY target/user-read-single-record*.jar /app/read/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]