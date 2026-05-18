#!/bin/sh

# https://fisco-bcos-documentation.readthedocs.io/zh_CN/latest/docs/tutorial/multihost.html

# 安装openssl, curl
# yum install -y openssl openssl-devel
# 安装Java（建议手动安装）
# yum install -y java-1.8.0-openjdk java-1.8.0-openjdk-devel
# 安装sshpass
# yum install -y sshpass

####################
user="root"
pass="roroishere"
master="192.168.0.1"
ips=("192.168.0.1" "192.168.0.2" "192.168.0.3" "192.168.0.4")

dbuser="root"
dbpass="roroishere"
####################

echo "#################### 第一步. 生成区块链节点配置 ####################"

# 创建目录
cd ~ && mkdir -p fisco && cd fisco

# 下载脚本
curl -#LO https://github.com/FISCO-BCOS/FISCO-BCOS/releases/download/v2.7.2/build_chain.sh && chmod u+x build_chain.sh

# 生成配置（master一个节点，其他两个节点）
for ip in ${ips[@]}
do
	if [ $ip == $master ];then
		echo "${ip}:1 agency 1" > ipconf
	else
		echo "${ip}:1 agency 1" >> ipconf
	fi
done

# 执行脚本
# https://fisco-bcos-documentation.readthedocs.io/zh_CN/latest/docs/manual/build_chain.html
# -l <IP list>                        [Required] "ip1:nodeNum1,ip2:nodeNum2" e.g:"192.168.0.1:2,192.168.0.2:3"
# -f <IP list file>[Optional] split by line, every line should be "ip:nodeNum agencyName groupList p2p_port,channel_port,jsonrpc_port". eg "127.0.0.1:4 agency1 1,2 30300,20200,8545"
# -p <Start Port>                     Default 30300,20200,8545 means p2p_port start from 30300, channel_port from 20200, jsonrpc_port from 8545
# -g <Generate guomi nodes>           Default no
# -G <channel use sm crypto ssl>      Default false, only works for guomi mode
# bash build_chain.sh -l 127.0.0.1:4 -p 30300,20200,8545 -g -G
bash build_chain.sh -f ipconf -p 30300,20200,8545 -g -G

# 检查
ls nodes/
# ip1  ip2  ip3  ...  cert

# SDK/GM配置文件路径：nodes/127.0.0.1/sdk/gm

# MySQL存储：https://fisco-bcos-documentation.readthedocs.io/zh_CN/latest/docs/tutorial/mysql_node.html
# 配置数据库类型为mysql
sed -i 's/type=rocksdb/type=mysql/g' ~/fisco/nodes/*/node0/conf/group.1.ini
# 配置数据库用户名和密码
sed -i 's/db_username=/db_username='$dbuser'/g' ~/fisco/nodes/*/node0/conf/group.1.ini
sed -i 's/db_passwd=/db_passwd='$dbpass'/g' ~/fisco/nodes/*/node0/conf/group.1.ini
# 配置数据库名为db_node*
for ip in ${ips[@]}
do
	if [ $ip == $master ];then
		sed -i 's/db_name=/db_name=db_node0/g' ~/fisco/nodes/$ip/node0/conf/group.1.ini
	else
		sed -i 's/db_name=/db_name=db_node0/g' ~/fisco/nodes/$ip/node0/conf/group.1.ini
	fi
done

echo "#################### 第二步. 拷贝区块链节点配置 ####################"

# 为每台机器创建操作目录~/fisco
for ip in ${ips[@]}
do
	# ssh root@127.0.0.1 "mkdir -p ~/fisco"
	sshpass -p $pass ssh $user@$ip "mkdir -p ~/fisco"
done

# 拷贝节点配置
for ip in ${ips[@]}
do
	# scp -r ~/fisco/nodes/127.0.0.1/ root@127.0.0.1:~/fisco
	sshpass -p $pass scp -r ~/fisco/nodes/$ip $user@$ip:~/fisco
done

echo "#################### 第三步. 启动多机N节点区块链系统 ####################"

# 启动所有节点
for ip in ${ips[@]}
do
	# ssh root@127.0.0.1 "bash ~/fisco/127.0.0.1/start_all.sh"
	sshpass -p $pass ssh $user@$ip "bash ~/fisco/$ip/start_all.sh"
done

# 打印日志
tail -f ~/fisco/*/node0/log/*

echo "#################### OK ####################"