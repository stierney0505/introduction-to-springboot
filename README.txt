
Run `./gradlew clean build` in a terminal at the root directory of this project to build the project.

server address is http://localhost:8080

Curl commands for non-get requests :
curl -X POST http://localhost:8080/api/hello/country
curl -X DELETE http://localhost:8080/api/goodbye/{countryName}

DB Queries :
select * from country