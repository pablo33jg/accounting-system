./gradlew build -x test
docker build . -t pablo32/tipos-polizas-con:0.0.1-snapshot
docker push pablo32/tipos-polizas-con:0.0.1-snapshot
