# Step 1: Build stage
FROM maven:3.9.3-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY src/ src/

# Build the project (this will generate proto classes properly)
RUN mvn clean package -DskipTests

# Step 2: Run stage
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy built JAR
COPY --from=build /app/target/grpc-lab-1.0-SNAPSHOT.jar ./grpc-lab.jar

EXPOSE 8081

ENTRYPOINT ["java","-jar","grpc-lab.jar"]
