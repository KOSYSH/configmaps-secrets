FROM docker.io/library/eclipse-temurin:17-jre-alpine
COPY target/lab18.jar /app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
