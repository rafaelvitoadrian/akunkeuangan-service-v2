#!/bin/bash

cd /opt/akun/lib || exit 1

export JAVA_OPTS="-Xms1G -Xmx2G -Xss256k -XX:+UseG1GC -XX:+HeapDumpOnOutOfMemoryError -Xlog:gc*:file=/opt/akun/logs/gc.log:time,uptime,level,tags:filecount=10,filesize=10M -Djava.net.preferIPv4Stack=true -agentlib:jdwp=transport=dt_socket,address=*:8787,server=y,suspend=n --add-opens=java.base/java.lang=ALL-UNNAMED --add-opens=java.base/java.time=ALL-UNNAMED --add-opens=java.base/java.util.function=ALL-UNNAMED --add-opens=java.base/java.util.regex=ALL-UNNAMED"

java $JAVA_OPTS -Dorg.apache.activemq.SERIALIZABLE_PACKAGES=* -jar /opt/akun/lib/akunkeuangan-service-v2.jar --spring.config.additional-location=/opt/akun/etc/manual/application.properties