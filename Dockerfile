FROM eclipse-temurin:17-jdk-alpine
MAINTAINER daryn
COPY endterm.jar my-backend-spring.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "my-backend-spring.jar"]