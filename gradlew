#!/bin/sh
# Gradle wrapper launcher. Requires gradle-wrapper.jar in gradle/wrapper/.
APP_HOME=$(cd "${0%/*}" && pwd -P)
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar
if [ ! -f "$CLASSPATH" ]; then
  echo "Gradle wrapper JAR is missing. Install Gradle and run: gradle wrapper"
  exit 1
fi
exec java -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
