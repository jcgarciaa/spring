FROM openjdk:8-jre-alpine
VOLUME /tmp
ARG LIBS_DIR=./out/artifacts/JavaBrains
ARG APP_FILE=${LIBS_DIR}/tutorial-javabrains.jar
COPY ${LIBS_DIR}/dependencies /usr/lib
COPY ${APP_FILE} /usr/lib/app.jar
ENTRYPOINT ["java", "-jar", "/usr/lib/app.jar"]