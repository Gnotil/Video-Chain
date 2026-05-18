#!/bin/sh

# 提前下载 jdk-8u301-linux-x64.tar.gz
# https://www.oracle.com/technetwork/java/javase/downloads/index.html

mkdir /usr/local/java/
tar -zxvf jdk-8u301-linux-x64.tar.gz -C /usr/local/java/

echo '' >> /etc/profile
echo 'export JAVA_HOME=/usr/local/java/jdk1.8.0_301' >> /etc/profile
echo 'export PATH=$JAVA_HOME/bin:$PATH' >> /etc/profile
echo 'export CLASSPATH=.:$JAVA_HOME/lib/dt.jar:$JAVA_HOME/lib/tools.jar' >> /etc/profile

source /etc/profile