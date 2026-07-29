#!/bin/bash

# Script para ejecutar suites de tests con resumen claro

echo "════════════════════════════════════════════════════"
echo "     SELECCIONA LA SUITE DE TESTS A EJECUTAR"
echo "════════════════════════════════════════════════════"
echo ""
echo "1) Booking Tests (11 tests)"
echo "2) Auth Tests (1 test)"
echo "3) Ping Tests (1 test)"
echo "4) Todas las Suites (13 tests)"
echo ""
read -p "Selecciona opción (1-4): " choice

case $choice in
    1)
        SUITE="SingleTest_Booking.xml"
        SUITE_NAME="Booking Tests"
        ;;
    2)
        SUITE="SingleTest_Auth.xml"
        SUITE_NAME="Auth Tests"
        ;;
    3)
        SUITE="SingleTest_Ping.xml"
        SUITE_NAME="Ping Tests"
        ;;
    4)
        SUITE="QA_BookerSuite.xml"
        SUITE_NAME="Todas las Suites"
        ;;
    *)
        echo "❌ Opción inválida"
        exit 1
        ;;
esac

echo ""
echo "════════════════════════════════════════════════════"
echo "  Ejecutando: $SUITE_NAME"
echo "════════════════════════════════════════════════════"
echo ""

# Ejecutar tests
mvn test -DsuiteXmlFile=src/test/resources/suites/$SUITE "$@" 2>&1 | tee test-output.log

echo ""
echo "════════════════════════════════════════════════════"
echo "                 RESUMEN DE PRUEBAS"
echo "════════════════════════════════════════════════════"

# Extraer datos
TESTS_RUN=$(grep "Tests run:" test-output.log | tail -1 | grep -oE '[0-9]+' | head -1)
FAILURES=$(grep "Tests run:" test-output.log | tail -1 | grep -oE 'Failures: [0-9]+' | grep -oE '[0-9]+')
ERRORS=$(grep "Tests run:" test-output.log | tail -1 | grep -oE 'Errors: [0-9]+' | grep -oE '[0-9]+')
SKIPPED=$(grep "Tests run:" test-output.log | tail -1 | grep -oE 'Skipped: [0-9]+' | grep -oE '[0-9]+')

# Calcular pasados
PASSED=$((TESTS_RUN - FAILURES - ERRORS - SKIPPED))

echo "Suite:            $SUITE_NAME"
echo "Total Tests:      $TESTS_RUN"
echo "✅ PASADOS:       $PASSED"
echo "❌ Fallos:        $FAILURES"
echo "⚠️  Errores:      $ERRORS"
echo "⏭️  Saltados:     $SKIPPED"
echo ""

if [ $FAILURES -eq 0 ] && [ $ERRORS -eq 0 ]; then
    echo "✅ ¡SUITE EJECUTADA CON ÉXITO!"
    echo "════════════════════════════════════════════════════"
    exit 0
else
    echo "❌ Hay tests fallidos"
    echo "════════════════════════════════════════════════════"
    exit 1
fi
