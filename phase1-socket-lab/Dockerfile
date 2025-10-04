FROM openjdk:17

# Set working directory inside container
WORKDIR /app

COPY src/main/java /app

# Compile Java files
RUN javac -d /app edu/distributedsystems/Server.java edu/distributedsystems/Client.java

# server port
EXPOSE 8080

# Run the server using full package name
CMD ["java", "-cp", "/app", "edu.distributedsystems.Server"]
