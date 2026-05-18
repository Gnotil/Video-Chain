kill -9 `lsof -t -i:10000` >/dev/null 2>&1
kill -9 `lsof -t -i:10001` >/dev/null 2>&1
kill -9 `lsof -t -i:10002` >/dev/null 2>&1
kill -9 `lsof -t -i:10003` >/dev/null 2>&1
kill -9 `lsof -t -i:8080` >/dev/null 2>&1
kill -9 `lsof -t -i:8761` >/dev/null 2>&1

netstat -tunlp