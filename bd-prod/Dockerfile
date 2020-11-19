# Dockerfile
 FROM mcr.microsoft.com/mssql/server:2017-CU12-ubuntu
# La imagen de Postgres permite agregar scripts personalizados 
# Se pueden usar para crear estructuras iniciales o cargar datos. 

COPY setup.sql /docker-entrypoint-initdb.d/

COPY *.sh /docker-entrypoint-initdb.d/

RUN chmod +x /docker-entrypoint-initdb.d/*.sh

CMD ./docker-entrypoint-initdb.d/init-user-db.sh
