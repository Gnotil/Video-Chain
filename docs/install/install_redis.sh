#!/bin/sh

yum install -y epel-release
yum install -y redis

# 设置密码
pass="roroishere"
sed -i 's/# requirepass foobared/requirepass '$pass'/g' /etc/redis.conf

# 其他配置
sed -i 's/protected-mode yes/protected-mode no/g' /etc/redis.conf
sed -i 's/bind 127.0.0.1/bind 0.0.0.0/g' /etc/redis.conf
sed -i 's/tcp-keepalive 300/tcp-keepalive 60/g' /etc/redis.conf
sed -i 's/stop-writes-on-bgsave-error yes/stop-writes-on-bgsave-error no/g' /etc/redis.conf

systemctl start redis.service