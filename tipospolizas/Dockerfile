FROM openjdk:11.0-jdk
COPY build/libs/tipospolizas-0.1-all.jar /opt/tipospolizas.jar
EXPOSE 8080
CMD ["java", "-Djava.awt.headless=true", "-Xms256m", "-Xmx256m", "-jar", "/opt/tipospolizas.jar"]
