
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

COPY pom.xml .

RUN mvn -q -e -DskipTests dependency:go-offline

COPY src/ src/

RUN sed -i 's#jdbc:postgresql://localhost:5432/#jdbc:postgresql://db:5432/#' src/main/resources/db.properties

RUN mvn -q -DskipTests package

FROM tomcat:9.0.87-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=build /app/target/foodtracker.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
