#!/bin/sh
netstat -an | grep LIST | grep 8080
sudo lsof -i tcp:8080 | grep LISTEN

