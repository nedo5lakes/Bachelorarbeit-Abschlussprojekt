FROM maven:3.9-eclipse-temurin-21

WORKDIR /app

COPY pom.xml /app/
COPY src/ /app/src/

RUN mvn clean compile

CMD ["mvn", "exec:java", "-Dexec.mainClass=Abschlussprojekt.demo.MachineSimulator"]
