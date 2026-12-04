
#!/bin/bash

# Stop if a command fails
set -e

echo "================================"
echo "       Starting Chronos"
echo "================================"

# Check Java
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed."
    exit 1
fi

# Check Maven
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed."
    exit 1
fi

# Check Java version
java -version

echo ""
echo "Starting Spring Boot..."

# Start Chronos
mvn spring-boot:run
