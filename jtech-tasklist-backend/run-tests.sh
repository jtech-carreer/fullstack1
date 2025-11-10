#!/bin/sh
# Script para executar testes no container

cd /app
./gradlew test --no-daemon --info
