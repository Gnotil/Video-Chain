#!/bin/sh

# 主节点不需要配置
master="192.168.0.1"
# 主节点不需要配置
nodeid="enter the master nodeid"

# 其他节点加入默认节点
# iptables -I INPUT -p tcp --dport 4001 -j ACCEPT
# ipfs bootstrap add /ip4/${master}/tcp/4001/ipfs/${nodeid}
ipfs bootstrap add /ip4/${master}/tcp/4001/ipfs/${nodeid}