mvn clean install -DskipTests
docker-compose up --build

docker-compose exec db psql -U postgres -d lab2db