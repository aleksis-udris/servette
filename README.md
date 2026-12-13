# About

`servette` is the backend server project behind [Sonette](https://github.com/aleksis-udris/Sonette) which processes, saves and serves all the information entered and observed in Sonette.

# Server Set-Up

## PostgreSQL

### Inside pgAdmin

This project includes a folder named `schema` which contains SQL files containing the schema and scheduler set up.

`sonette_schema.sql` - contains the schema, tables and views.

`scheduler_addition.sql` - contains the pg_timetable scheduler commands.

Both files can safely be executed and contain everything they require to be successfully executed.

### Ouside (pg_timetable and Servy)

#### pg_timetable



Download pg_timetable executable

Make sure your PostgreSQL server is up and running and has a role with CREATE privilege for a target database, e.g.

```
my_database=> CREATE ROLE scheduler LOGIN PASSWORD 'somestrong';
my_database=> GRANT CREATE ON DATABASE my_database TO scheduler;
``` 

Initialize the scheduling schema before creating jobs:

```
pg_timetable --init postgresql://scheduler:somestrong@localhost/my_database --clientname=vacuumer
```

Create a new job as scheduler, e.g. run VACUUM each night at 00:30
```
my_database=> SELECT timetable.add_job('frequent-vacuum', '30 0 * * *', 'VACUUM');

add_job
---------
    3
(1 row)
```

Run the pg_timetable

```
pg_timetable postgresql://scheduler:somestrong@localhost/my_database --clientname=vacuumer
```


## Spring Boot

The backend is in the `servette` directory and requires Java 17 and PostgreSQL. First, execute `schema/sonette_schema.sql` against the target database.

From the repository root, copy the example configuration and edit it with the database credentials, a strong JWT secret, and the storage directory:

```powershell
Copy-Item servette\src\main\resources\application.properties.example servette\src\main\resources\application.properties
```

Run the tests and start the server with the Gradle wrapper:

```powershell
cd servette
.\gradlew.bat test
.\gradlew.bat bootRun
```

### DNS configuration

The servers DNS configuration was done via Cloudflare and it's accompanying cloudflared terminal tool.

For information on DNS configuration utilizing cloudflared tunnel refer to [the official cloudflare "getting started" guide](https://developers.cloudflare.com/tunnel/get-started/)