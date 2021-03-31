FROM openjdk:8-jre-alpine
VOLUME /tmp
ARG LIBS_DIR=./target
ARG APP_FILE=${LIBS_DIR}/JavaBrains-1.0.jar
#COPY ${LIBS_DIR}/dependencies /usr/lib
COPY ${APP_FILE} /usr/lib/app.jar
ENTRYPOINT ["java", "-jar", "/usr/lib/app.jar"]
