# ----------- BUILDER STAGE -----------
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Install Maven
RUN apt-get update && apt-get install -y wget curl tar \
    && rm -rf /var/lib/apt/lists/* \
    && wget https://archive.apache.org/dist/maven/maven-3/3.8.5/binaries/apache-maven-3.8.5-bin.tar.gz \
    && tar -xzf apache-maven-3.8.5-bin.tar.gz -C /opt \
    && ln -s /opt/apache-maven-3.8.5/bin/mvn /usr/bin/mvn

# Set build arg for local Maven repo
ARG M2_REPO=/root/.m2

# Copy studentbuilder first
COPY studentbuilder /app/studentbuilder

# Install studentbuilder to local Maven repo inside container
RUN mvn -f /app/studentbuilder/pom.xml -Dmaven.repo.local=$M2_REPO install -DskipTests

# Copy studentfactory
COPY studentfactory /app/studentfactory

# Build studentfactory using local Maven repo (which now contains studentbuilder)
RUN mvn -f /app/studentfactory/pom.xml -Dmaven.repo.local=$M2_REPO clean package -DskipTests

# ----------- RUNTIME STAGE -----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the JAR from builder stage
COPY --from=builder /app/studentfactory/target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]
