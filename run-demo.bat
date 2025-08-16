@echo off
cd demo
call mvn clean package -DskipTests
if exist target\demo-0.0.1-SNAPSHOT.jar (
    java -jar target\demo-0.0.1-SNAPSHOT.jar
) else (
    echo No se encontró el archivo JAR. Verifica que la compilación fue exitosa.
    pause
)
