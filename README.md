# Airplane-Ticket-Sale
Author: Donald Sam

Build docker image
docker build -t <account>/my-app:0.0.1 .
docker build -t my-app:0.0.1 .


Push docker image to Docker Hub
docker image push <account>/my-app:0.0.1


Docker run
docker run -d my-app:0.0.1

Create network:
docker network create sam-network

Start MySQL in sam-network
docker run --network sam-network --name mysql-build -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0-debian

Run your application in sam-network
docker run --name my-app --network sam-network -p 8080:8080 -e DBMS_CONNECTION=jdbc:mysql://mysql-build:3306/airplane_ticket_sale my-app:0.0.1


Build Docker local
docker run --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root -d mysql:8.0-debian