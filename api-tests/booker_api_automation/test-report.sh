#!/bin/bash

# Script para ejecutar tests y mostrar resumen claro

echo "════════════════════════════════════════════════════"
echo "  Ejecutando Tests - Booker API Automation"
echo "════════════════════════════════════════════════════"
echo ""

# Ejecutar tests
mvn test -DsuiteXmlFile=src/test/resources/suites/QA_BookerSuite.xml "$@" 2>&1 | tee test-output.log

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

echo "Total Tests:      $TESTS_RUN"
echo "✅ PASADOS:       $PASSED"
echo "❌ Fallos:        $FAILURES"
echo "⚠️  Errores:      $ERRORS"
echo "⏭️  Saltados:     $SKIPPED"
echo ""

if [ $FAILURES -eq 0 ] && [ $ERRORS -eq 0 ]; then
    echo "✅ ¡TODOS LOS TESTS PASARON!"
    echo "════════════════════════════════════════════════════"
    exit 0
else
    echo "❌ Hay tests fallidos"
    echo "════════════════════════════════════════════════════"
    exit 1
fi
