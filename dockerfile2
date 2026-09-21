FROM eclipse-temurin:11-jre-jammy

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

# Create user akun with password: akun
RUN useradd -m -d /opt/akun -s /bin/bash akun && \
    echo "akun:akun" | chpasswd

# Give akun sudo access without password
RUN echo "akun ALL=(ALL) NOPASSWD:ALL" > /etc/sudoers.d/akun && \
    chmod 440 /etc/sudoers.d/akun

# Create directories
RUN mkdir -p /opt/akun/lib /opt/akun/etc/manual /opt/akun/logs

# Copy application libraries
COPY target/akunkeuangan-service-v2-0.0.1-SNAPSHOT.jar /opt/akun/lib/akunkeuangan-service-v2.jar

# Copy application properties
COPY src/main/resources/application_docker.properties /opt/akun/etc/manual/application.properties

# Give ownership to akun
RUN chown -R akun:akun /opt/akun

# Verify Java
RUN java -version

# Create startup script
COPY start.sh /opt/akun/start-akun.sh
RUN chmod +x /opt/akun/start-akun.sh && chown akun:akun /opt/akun/start-akun.sh

EXPOSE 8080

# Use akun user
USER akun

WORKDIR /opt/akun

CMD ["/opt/akun/start-akun.sh"]