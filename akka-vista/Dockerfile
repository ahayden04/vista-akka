# Production multi-stage container build for VA VistA + IHS RPMS -> Akka SDK 3.7.3
# Note: Build from the repository root so both akka-vista-estate/ and akka-vista/ are in context:
#   podman build -f akka-vista/Dockerfile --secret id=m2settings,src=$HOME/.m2/settings.xml -t vista-akka:3.7.3 .
# (Equivalent to the repo-root Dockerfile.)

FROM docker.io/library/maven:3.9.9-eclipse-temurin-21-jammy AS build
WORKDIR /app

COPY akka-vista-estate/pom.xml akka-vista-estate/pom.xml
COPY akka-vista-estate/common akka-vista-estate/common
COPY akka-vista-estate/rpc-services akka-vista-estate/rpc-services
COPY akka-vista/pom.xml akka-vista/pom.xml
COPY akka-vista/src akka-vista/src
COPY docs/data/va_east_global_tree.tsv.gz docs/data/va_east_global_tree.tsv.gz
COPY docs/data/va_east_xpar.tsv docs/data/va_east_xpar.tsv
COPY docs/data/va_east_globals_full.tsv docs/data/va_east_globals_full.tsv
COPY docs/data/tier1_certified_rpcs.txt docs/data/tier1_certified_rpcs.txt

RUN --mount=type=secret,id=m2settings,target=/root/.m2/settings.xml \
    mvn -B -q -f akka-vista-estate/common/pom.xml -DskipTests install && \
    mvn -B -q -f akka-vista-estate/rpc-services/pom.xml -DskipTests install && \
    mvn -B -q -f akka-vista/pom.xml -DskipTests -Ddocker.skip=true \
      package dependency:copy-dependencies -DincludeScope=runtime -DoutputDirectory=/app/libs && \
    cp /app/akka-vista/target/akka-vista-*.jar /app/libs/

FROM docker.io/library/eclipse-temurin:21-jre-jammy AS runtime
RUN useradd -r -u 10001 -m akka && mkdir -p /app/libs /app/docs/data && chown -R akka:akka /app
WORKDIR /app
USER 10001

COPY --from=build --chown=akka:akka /app/libs /app/libs
COPY --from=build --chown=akka:akka /app/docs/data /app/docs/data

EXPOSE 9000
ENV JAVA_OPTS="-XX:+UseZGC -XX:MaxRAMPercentage=75.0"
ENTRYPOINT ["sh", "-c", "if [ -n \"$AKKA_CONFIG_RESOURCE\" ]; then exec java $JAVA_OPTS -cp '/app/libs/*' -Dconfig.resource=$AKKA_CONFIG_RESOURCE -Dakka.runtime.http-interface=0.0.0.0 -Dakka.javasdk.dev-mode.project-artifact-id=akka-vista -Dakka.javasdk.dev-mode.project-group-id=com.example kalix.runtime.AkkaRuntimeMain; else exec java $JAVA_OPTS -cp '/app/libs/*' -Dakka.javasdk.dev-mode.enabled=true -Dakka.runtime.http-interface=0.0.0.0 -Dakka.javasdk.dev-mode.project-artifact-id=akka-vista -Dakka.javasdk.dev-mode.project-group-id=com.example kalix.runtime.AkkaRuntimeMain; fi"]
