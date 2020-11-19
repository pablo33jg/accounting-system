#!/bin/bash
./docker-entrypoint-initdb.d/create-database.sh & /opt/mssql/bin/sqlservr --accept-eula #& /opt/mssql/bin/sqlservr --accept-eula
