FROM zookeeper:3.9

USER root
RUN apt-get update \
    && apt-get install -y --no-install-recommends curl ca-certificates \
    && rm -rf /var/lib/apt/lists/* \
    && mkdir -p /opt/jmx \
    && curl -fsSL -o /opt/jmx/jmx_prometheus_javaagent.jar \
        "https://repo1.maven.org/maven2/io/prometheus/jmx/jmx_prometheus_javaagent/0.20.0/jmx_prometheus_javaagent-0.20.0.jar"

COPY jmx-zookeeper.yml /opt/jmx/config.yml

ENV JVMFLAGS="-javaagent:/opt/jmx/jmx_prometheus_javaagent.jar=9404:/opt/jmx/config.yml"

USER zookeeper
