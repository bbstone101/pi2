#!/bin/sh
mvn clean
mvn p2:site
#mvn jetty:run
mvn jetty:start &
