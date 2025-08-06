FROM rockylinux:9

# Install EPEL, Java, and Maven
RUN dnf install -y epel-release \
    && dnf install -y java-17-openjdk maven telnet \
    && dnf clean all

# Set JAVA_HOME environment variable
ENV JAVA_HOME=/usr/lib/jvm/java-11-openjdk

# Set working directory
WORKDIR /app

# Build the project
#RUN mvn clean install -DskipTests=true -U && \
#    mvn clean package -Dquarkus.package.type=uber-jar -DskipTests=true

COPY api/target/cat-api-2.0.0-runner.jar cat4fair-api-runner.jar

EXPOSE 8080

CMD ["java", "-jar", "cat4fair-api-runner.jar"]