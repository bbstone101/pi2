#!/bin/sh

## change JAVA_HOME variable to your jdk/jre home(java8/11 will be OK)
export JAVA_HOME=/Library/Java/JavaVirtualMachines/zulu-11.jdk/Contents/Home

##
mvn clean
mvn p2:site
#mvn jetty:run
mvn jetty:start &
