#!/usr/bin/env sh
#cd bd
#docker-compose up -d
#docker-compose stop
#docker-compose rm -f

cd registry
./gradlew clean pushImage

cd ../gateway
./gradlew clean pushImage

cd ../monitor
./gradlew clean pushImage

cd ../login
./gradlew clean pushImage

cd ../cuentas
./gradlew clean pushImage

cd ../empresas
./gradlew clean pushImage

cd ..
