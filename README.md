# Lab 12 Git : Containerisation d'une Architecture Microservices avec Docker

Dépôt : `https://github.com/lahsainiyassine/lab12-git`

Architecture à 3 microservices Spring Boot (`user-service` `:8081`, `product-service` `:8082`, `order-service` `:8083` utilisant `RestTemplate` + `USER_SERVICE_URL` / `PRODUCT_SERVICE_URL`), avec un `Dockerfile` dédié par service et déploiement sur réseau Docker `microservices-net`.

## Commandes principales

```bash
docker network create microservices-net
# Compiler les 3 services puis lancer les 3 conteneurs reliés sur microservices-net
```

## Captures d'écran d'exécution

### 1. Packaging Maven des 3 microservices (`user`, `product`, `order`)
![Packaging Maven des 3 microservices (`user`, `product`, `order`)](screenshots/01-build-trois-microservices.png)

### 2. Test E2E live `order-service` → `user-service` & `product-service`
![Test E2E live `order-service` → `user-service` & `product-service`](screenshots/02-communication-inter-services-live.png)

### 3. Dockerfiles et commandes réseau dédié `microservices-net`
![Dockerfiles et commandes réseau dédié `microservices-net`](screenshots/03-dockerfiles-et-reseau-microservices.png)
