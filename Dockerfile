# ============================================================
# Stage 1: Build
# ============================================================
FROM maven:3.9.11-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy pom first to take advantage of Docker layer caching
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline -B

#Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests -B

# ============================================================
# Stage 2: Runtime
# ============================================================
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Create a dedicated non-root user
RUN groupadd --system spring \
    && useradd --system --gid spring --create-home spring

# Copy only the generated JAR
COPY --from=builder /app/target/*.jar app.jar

# Make the application owned by the non-root user
RUN chown spring:spring /app/app.jar

USER spring:spring

# Spring Boot default port
EXPOSE 8080


# JVM/container-friendly configuration
ENTRYPOINT ["java", \
    "-XX:+UseContainerSupport", \
    "-XX:MaxRAMPercentage=75.0", \
    "-Djava.security.egd=file:/dev/./urandom", \
    "-jar", \
    "app.jar"]