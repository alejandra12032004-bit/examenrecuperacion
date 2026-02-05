#!/bin/sh
# Maven Wrapper script

set -e

MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-"$PWD"}"
MAVEN_OPTS="$(concat_lines "$MAVEN_OPTS")"
export MAVEN_PROJECTBASEDIR

MAVEN_WRAPPER_JAR_PATH="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"

if [ -r "$MAVEN_WRAPPER_JAR_PATH" ]; then
    WRAPPER_JAR="$MAVEN_WRAPPER_JAR_PATH"
fi

# For Cygwin or MSYS, switch paths to Windows format before running java
if command -v cygpath > /dev/null 2>&1; then
    [ -n "$JAVA_HOME" ] && JAVA_HOME=$(cygpath --path --windows "$JAVA_HOME")
    [ -n "$MAVEN_PROJECTBASEDIR" ] && MAVEN_PROJECTBASEDIR=$(cygpath --path --windows "$MAVEN_PROJECTBASEDIR")
fi

exec java -classpath "$WRAPPER_JAR" \
  "-Dmaven.home=${MAVEN_HOME}" \
  "-Dmaven.multiModuleProjectDirectory=${MAVEN_PROJECTBASEDIR}" \
  org.apache.maven.wrapper.MavenWrapperMain "$@"
