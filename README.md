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


## FastAPI

For information about setting up uv refer to [the official uv installation guide](https://docs.astral.sh/uv/getting-started/installation/).

### Enviornmental variables

Open the terminal and navigate to the api directory:

```
cd C:/path/to/servette/api
```

Clone the enviornment file with:

```
cl .env.example .env
```

Populate the enviornment and populate the variables.

### Setting up the server

First, to download all the packages necessary for operation run:

```
uv sync
```

After the sync has completed. To run the production server run:

```
uv run fastapi run ./src/api/__init__.py
```

To run the development server run:

```
uv run fastapi dev ./src/api/__init__.py
```

If you want the server to run on a port other than `port 8000` append the following snippet to the end of the previus command:

```
--port 8000
```

### DNS configuration

The servers DNS configuration was done via Cloudflare and it's accompanying cloudflared terminal tool.

For information on DNS configuration utilizing cloudflared tunnel refer to [the official cloudflare "getting started" guide](https://developers.cloudflare.com/tunnel/get-started/)