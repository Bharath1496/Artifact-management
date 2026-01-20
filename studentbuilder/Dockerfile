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

# Copy studentbuilder project
COPY studentbuilder /app/studentbuilder

# Build studentbuilder and install into local Maven repo
RUN mvn -f /app/studentbuilder/pom.xml -Dmaven.repo.local=$M2_REPO clean install -DskipTests

# ----------- RUNTIME STAGE -----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy only the jar from target (normal jar, no fat jar)
COPY --from=builder /app/studentbuilder/target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]
