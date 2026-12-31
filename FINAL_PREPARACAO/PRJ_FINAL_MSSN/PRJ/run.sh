#!/bin/sh
# Compila e abre a simulacao. Com "./run.sh test" corre os testes.
cd "$(dirname "$0")" || exit 1
mkdir -p bin
javac -encoding UTF-8 -cp core.jar -d bin $(find src test -name '*.java') || exit 1
cp src/*.png bin/

if [ "$1" = "test" ]; then
    java -Djava.awt.headless=true -cp bin:core.jar ecosystem.EcossistemaTest
else
    java -cp bin:core.jar tools.ProcessingSetup
fi
