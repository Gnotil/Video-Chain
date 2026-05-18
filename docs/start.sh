cd ~

[[ ! `netstat -tunlp | grep 3306` ]] && systemctl start mariadb.service
[[ ! `netstat -tunlp | grep 6379` ]] && systemctl start redis.service

cd ~/video-chain

if [[ ! `netstat -tunlp | grep 8848` ]]; then
	sh nacos/bin/startup.sh -m standalone &
	sleep 5
	echo "nacos OK......"
else
	echo "nacos already started......"
fi

if [[ ! `netstat -tunlp | grep 8080` ]]; then
	nohup java -jar web/gateway.jar --server.port=8080 >/dev/null 2>&1 &
	sleep 5
	echo "gateway OK......"
else
	echo "gateway already started......"
fi

if [[ ! `netstat -tunlp | grep 10000` ]]; then
	nohup java -jar web/service-auth.jar --server.port=10000 >/dev/null 2>&1 &
	sleep 5
	echo "auth OK......"
else
	echo "auth already started......"
fi

if [[ ! `netstat -tunlp | grep 10001` ]]; then
	nohup java -jar web/service-admin.jar --server.port=10001 >/dev/null 2>&1 &
	sleep 5
	echo "admin OK......"
else
	echo "admin already started......"
fi

if [[ ! `netstat -tunlp | grep 10002` ]]; then
	nohup java -jar web/service-video.jar --server.port=10002 >/dev/null 2>&1 &
	sleep 5
	echo "video OK......"
else
	echo "video already started......"
fi

if [[ ! `netstat -tunlp | grep 10003` ]]; then
	nohup java -jar web/service-evidence.jar --server.port=10003 >/dev/null 2>&1 &
	sleep 5
	echo "evidence OK......"
else
	echo "evidence already started......"
fi

cd ~

netstat -tunlp

ps -aux | grep jar