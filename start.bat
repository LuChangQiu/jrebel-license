@echo off
cd /d "%~dp0"
java -jar "target\jrebel-license-1.0-SNAPSHOT-jar-with-dependencies.jar" %*
