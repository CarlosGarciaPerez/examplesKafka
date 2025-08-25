FROM openjdk:17
LABEL authors="devCarlosGarcia"

WORKDIR /app
COPY ./build/libs/newsa-api-0.0.1-SNAPSHOT.jar .

EXPOSE 8080

CMD ["sh","-c", "java -jar newsa-api-0.0.1-SNAPSHOT.jar"]

