FROM openjdk:8u171-jre-slim
MAINTAINER Aqui tu nombre "kw_z@hotmail.com"
COPY service.jar /opt/service.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Djava.awt.headless=true", "-Xms256m", "-Xmx256m", "-jar", "/opt/service.jar"]
