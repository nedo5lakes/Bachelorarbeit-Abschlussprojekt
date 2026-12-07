docker compose up --build -d um Container zu starten
überprüfen ob der Container läuft mit docker compose ps
Maschine wird automatisch gestartet 

Um die Daten von der Maschine zu sehen folgendes eingeben : 
docker compose exec mqtt-broker mosquitto_sub -h localhost -t "machines/+/data" -v
Damit werden alle 3 Maschinen abboniert , wegen dem "+" Zeichen 
Dann ein zweites Terminal öffnen um einen Befehl über den MQTT Broker zu senden
docker compose exec mqtt-broker mosquitto_pub -h localhost -t "machines/1/commands" -m "START"
Mit diesem Befehl wird die erste Maschine gestartet , nun steigt ihre Temperatur schrittweise an
Diese Veränderung der Temperatur wird in dem ersten Terminal angezeigt .

Dies ist nur eine vorläufige Version von dem Abschlussprojekt in Rahmen meiner Bachelorarbeit .
in der Repo befindet sich auch eine PDF Datei die meine Entscheidungen  detailliert erklärt .
Das ganze System wird erweitert durch ein Backend , mehreren Interfaces die eine protkollunabhängige Kommunikation ermöglichen , und Web UI  

