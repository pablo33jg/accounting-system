sleep 30s

/opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P '3124ep5PRO1' -d master -i ./docker-entrypoint-initdb.d/setup.sql
