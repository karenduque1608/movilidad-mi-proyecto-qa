#!/bin/bash

# Script para ejecutar tests de Appium

MODULE=${1:-android}
CONFIG=${2:-karenalexandraduquesolarte}
SERVER=${3:-0}

echo "================================"
echo "Ejecutando Tests: $MODULE"
echo "Config: $CONFIG"
echo "Server: $SERVER"
echo "================================"

cd /Users/karenalexandraduquesolarte/AutomationFrameworks/GitHub/movilidad-mi-proyecto-qa/$MODULE

# Compilar
echo "Compilando..."
mvn clean compile test-compile

# Ejecutar tests con TestNG
echo "Ejecutando tests..."
java -Dserver=$SERVER -Dconfig=$CONFIG \
  -cp "target/test-classes:target/classes:$(mvn dependency:build-classpath -q -Dmdep.outputFile=/dev/stdout)" \
  org.testng.TestNG testng.xml 2>&1

echo "Pruebas completadas"
