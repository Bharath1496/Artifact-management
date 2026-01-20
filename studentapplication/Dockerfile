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

# Copy all projects from root
COPY studentbuilder /app/studentbuilder
COPY studentfactory /app/studentfactory
COPY studentapplication /app/studentapplication

# Use host .m2 repo for projects 1 & 2
RUN mvn -f /app/studentbuilder/pom.xml -Dmaven.repo.local=$M2_REPO install -DskipTests
RUN mvn -f /app/studentfactory/pom.xml -Dmaven.repo.local=$M2_REPO install -DskipTests


RUN mvn -f /app/studentapplication/pom.xml -Dmaven.repo.local=$M2_REPO clean package -DskipTests

# ----------- RUNTIME STAGE -----------
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the fat jar from builder stage
COPY --from=builder /app/studentapplication/target/*-jar-with-dependencies.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
