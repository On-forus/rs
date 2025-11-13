
ARG IMAGE_TAG_MVN= ##
ARG IMAGE_TAG_JRE= ##

FROM $IMAGE_TAG_MVN AS build
ARG MAVEN_REPO_REMOTE

COPY .m2/ /root/.m2/
WORKDIR /build/
COPY pom.xml .
RUN mvn dependency:go-offline -Dmaven.repo.remote=${MAVEN_REPO_REMOTE}
COPY src /build/src/
RUN mvn package -DskipTests -Dmaven.repo.remote=${MAVEN_REPO_REMOTE}

#Run stage
FROM $IMAGE_TAG_JRE
RUN mkdir -p /opt/resignationservice/some
COPY --from=build /build/target/*.jar /opt/resignationservice/app.jar
ENTRYPOINT ["java", "-jar", "/opt/resignationservice/app.jar"]
