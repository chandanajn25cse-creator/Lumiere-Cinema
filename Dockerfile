FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
RUN apt-get update && apt-get install -y ant
COPY . .
RUN ant clean dist

FROM tomcat:10.1-jdk21-temurin
COPY --from=build /app/dist/LumiereCinema.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
