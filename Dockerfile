FROM openjdk
EXPOSE 8080
ADD target/sofy_docker.jar sofy_docker.jar
ENTRYPOINT ["java", "-jar","/sofy.jar"]