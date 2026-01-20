# ----------- BUILDER STAGE -----------
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Install Maven
RUN apt-get update && apt-get install -y wget curl tar \
    && rm -rf /var/lib/apt/lists/* \
    && wget https://archive.apache.org/dist/maven/maven-3/3.8.5/binaries/apache-maven-3.8.5-bin.tar.gz \
    && tar -xzf apache-maven-3.8.5-bin.tar.gz -C /opt \
    && ln -s /opt/apache-maven-3.8.5/bin/mvn /usr/bin/mvn

# Copy only studentapplication
COPY . /app/studentapplication
# Copy custom settings.xml
COPY settings.xml /root/.m2/settings.xml

# Build studentapplication using Nexus
RUN mvn -s /root/.m2/settings.xml -f /app/studentapplication/pom.xml clean package -DskipTests

# ----------- RUNTIME STAGE -----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the fat jar from builder stage
COPY --from=builder /app/studentapplication/target/*-jar-with-dependencies.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
