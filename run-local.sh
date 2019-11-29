#!/usr/bin/env sh
#cd bd
#docker-compose up -d
#docker-compose stop
#docker-compose rm -f

cd registry
./gradlew clean buildImage

cd ../gateway
./gradlew clean buildImage

cd ../monitor
./gradlew clean buildImage

cd ../login
./gradlew clean buildImage

cd ../cuentas
./gradlew clean buildImage

cd ../empresas
./gradlew clean buildImage

cd ..

docker-compose up
docker-compose stop
docker-compose rm -f
