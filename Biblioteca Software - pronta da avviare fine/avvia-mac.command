#!/bin/bash
cd "$(dirname "$0")"
if ! command -v java >/dev/null 2>&1; then
  echo "Java non è installato. Scaricalo da https://adoptium.net (versione 21) e riprova."
  read -p "Premi Invio per chiudere..."; exit 1
fi
echo "Avvio della Biblioteca Software..."
echo "Apri il browser su: http://localhost:8000"
echo "Per fermare il programma chiudi questa finestra."
( sleep 3; open "http://localhost:8000" ) &
java -jar biblioteca-software.jar
