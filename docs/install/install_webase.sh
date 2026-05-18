#!/bin/sh

# https://webasedoc.readthedocs.io/zh_CN/latest/docs/WeBASE/install.html

# 安装openssl, curl
# yum install -y openssl openssl-devel
# 安装Java（建议手动安装）
# yum install -y java-1.8.0-openjdk java-1.8.0-openjdk-devel
# 安装MySQL
# yum install -y mariadb*
# 启动MySQL
# systemctl start mariadb.service
# 初始化MySQL
# mysql_secure_installation
# 安装Python
# yum install -y python36
# yum install -y python36-pip
# 安装PyMySQL
# pip3 install PyMySQL

cd ~

# 下载WeBASE
wget https://osp-1257653870.cos.ap-guangzhou.myqcloud.com/WeBASE/releases/download/v1.5.3/webase-deploy.zip
unzip webase-deploy.zip
cd webase-deploy
# 修改参数common.properties
master="192.168.0.1"
username="root"
password="roroishere"
sed -i 's/mysql.user=dbUsername/mysql.user='$username'/g' common.properties
sed -i 's/mysql.password=dbPassword/mysql.password='$password'/g' common.properties
sed -i 's/sign.mysql.user=dbUsername/sign.mysql.user='$username'/g' common.properties
sed -i 's/sign.mysql.password=dbPassword/sign.mysql.password='$password'/g' common.properties
sed -i 's/encrypt.type=0/encrypt.type=1/g' common.properties
sed -i 's/encrypt.sslType=0/encrypt.sslType=1/g' common.properties
sed -i 's/if.exist.fisco=no/if.exist.fisco=yes/g' common.properties
sed -i 's/fisco.dir=\/data\/app\/nodes\/127.0.0.1/fisco.dir=\/root\/fisco\/'$master'/g' common.properties
# mysql.user=root
# mysql.password=365libtopdaydayUP
# sign.mysql.user=root
# sign.mysql.password=365libtopdaydayUP
# encrypt.type=1
# encrypt.sslType=1
# if.exist.fisco=yes
# fisco.dir=/root/fisco/127.0.0.1

# 部署并启动所有服务
python3 deploy.py installAll
# python deploy.py startAll
# python deploy.py stopAll

# 检查channel
ps -ef | grep node
netstat -anlp | grep 20200

# 检查webase-web
ps -ef | grep webase | grep nginx
netstat -anlp | grep 5000

# 检查webase-node-mgr
ps -ef | grep webase.node.mgr
netstat -anlp | grep 5001

# 检查webase-front
ps -ef | grep webase.front
netstat -anlp | grep 5002

# 检查webase-sign
ps -ef | grep webase.sign
netstat -anlp | grep 5004

# http://{deployIP}:{webPort}
# 示例：http://localhost:5000