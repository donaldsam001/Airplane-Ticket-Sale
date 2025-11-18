# Airplane-Ticket-Sale
Author: Donald Sam


## 🌐Socials
[![LinkedIn](https://img.shields.io/badge/LinkedIn-%230077B5.svg?logo=linkedin&logoColor=white)](https://linkedin.com/in/van-sam-nong-1027a237b) 

# 💻Tech Stack
![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=java&logoColor=white) ![AWS](https://img.shields.io/badge/AWS-%23FF9900.svg?style=for-the-badge&logo=amazon-aws&logoColor=white) ![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white) ![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens) ![MySQL](https://img.shields.io/badge/mysql-%2300f.svg?style=for-the-badge&logo=mysql&logoColor=white) ![Postman](https://img.shields.io/badge/Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white) ![Docker](https://img.shields.io/badge/docker-%230db7ed.svg?style=for-the-badge&logo=docker&logoColor=white)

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
