FROM ubuntu:22.04

ENV JAVA_HOME=/opt/java/jdk-11.0.32
ENV PATH="${JAVA_HOME}/bin:${PATH}"

WORKDIR /app

# Install system utilities, monitoring tools, network tools, etc.
RUN apt-get update && \
    apt-get install -y --no-install-recommends \
    ca-certificates \
    curl \
    wget \
    vim \
    nano \
    telnet \
    sudo \
    grep \
    socat \
    && rm -rf /var/lib/apt/lists/*

# Install Oracle JDK 11.0.32
COPY jdk-11.0.32_linux-x64_bin.tar.gz /tmp/

RUN mkdir -p /opt/java && \
    tar -xzf /tmp/jdk-11.0.32_linux-x64_bin.tar.gz -C /opt/java && \
    rm /tmp/jdk-11.0.32_linux-x64_bin.tar.gz

# Create user SE with password: se
RUN useradd -m -d /opt/akun -s /bin/bash akun && \
    echo "akun:akun" | chpasswd

# Give SE sudo access without password
RUN echo "akun ALL=(ALL) NOPASSWD:ALL" > /etc/sudoers.d/akun && \
    chmod 440 /etc/sudoers.d/akun

# Create directories
RUN mkdir -p /opt/akun/lib /opt/akun/etc/manual /opt/akun/logs

# Copy application libraries
COPY target/akunkeuangan-service-v2-0.0.1-SNAPSHOT.jar /opt/akun/lib/akunkeuangan-service-v2.jar

# Copy application properties
COPY /src/main/resources/application_docker.properties /opt/akun/etc/manual/application.properties

# Give ownership to SE
RUN chown -R akun:akun /opt/akun

# Verify Java
RUN java -version

# Create startup script
COPY start.sh /opt/akun/start-akun.sh

RUN chmod +x /opt/akun/start-akun.sh

# Use SE user
USER akun

WORKDIR /opt/akun

CMD ["/opt/akun/start-akun.sh"]