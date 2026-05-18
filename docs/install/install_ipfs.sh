#!/bin/sh

# 基础依赖
# yum install -y vim
# yum install -y wget
# yum install -y lrzsz

# IPFS下载
wget https://github.com/ipfs/go-ipfs/releases/download/v0.4.23/go-ipfs_v0.4.23_linux-amd64.tar.gz
mv go-ipfs_v0.4.23_linux-amd64.tar.gz go-ipfs.tar.gz

# IPFS安装
tar -zxvf go-ipfs.tar.gz
cd go-ipfs
./install.sh

# IPFS配置
ipfs init
ipfs config --json API.HTTPHeaders.Access-Control-Allow-Origin '["*"]'
ipfs config --json API.HTTPHeaders.Access-Control-Allow-Methods '["*"]'
ipfs config --json API.HTTPHeaders.Access-Control-Allow-Credentials '["true"]'

# 修改节点API和Gateway配置，防止端口冲突
sed -i 's/\/ip4\/127.0.0.1\/tcp\/5001/\/ip4\/0.0.0.0\/tcp\/5011/g' ~/.ipfs/config
sed -i 's/\/ip4\/127.0.0.1\/tcp\/8080/\/ip4\/0.0.0.0\/tcp\/8090/g' ~/.ipfs/config

# 私有网络
# git clone https://github.com/Kubuxu/go-ipfs-swarm-key-gen.git
# cd go-ipfs-swarm-key-gen/ipfs-swarm-key-gen
# go build
# ./ipfs-swarm-key-gen > ~/.ipfs/swarm.key
echo "/key/swarm/psk/1.0.0/" >> swarm.key
echo "/base16/" >> swarm.key
echo "2b6fe153ec158234f69894c6c1fbc23dc59a31196d487c4f5b4cebee49c1c28b" >> swarm.key
mv swarm.key ~/.ipfs/

# 删除公网节点
ipfs bootstrap rm --all

# IPFS后台运行（exit退出shell）
nohup ipfs daemon &

# 查看默认节点ID
# ipfs id

# https://cloudflare-ipfs.com/ipfs/QmXnnyufdzAWL5CqZ2RnSNgPbvCc1ALT73s6epPrRnZ1Xy