FROM eclipse-temurin:21-jdk

# Install additional tools for development
RUN apt-get update && apt-get install -y \
    bash \
    vim \
    git \
    && rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /app

# Copy the source code
COPY . /app

# Set default command to bash for development
CMD ["/bin/bash"]