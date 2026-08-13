FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/interview-prep-api-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java -XX:MaxRAMPercentage=75 -Dserver.port=${PORT:-8080} -jar app.jar"]
