FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/docker-demo.jar docker-demo.jar

EXPOSE 8080

ENTRYPOINT [ "java","-jar","docker-demo.jar" ]