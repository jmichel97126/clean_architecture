# Simple Demo - Clean Architecture

Projet de démonstration minimal en **Spring Boot 4** et **Java 25** pour comprendre la Clean Architecture.

## Objectif

Montrer comment séparer les responsabilités en 4 couches :

- **Domain** : règles métier pures
- **Application** : cas d'usage + ports (interfaces)
- **Infrastructure** : implémentation technique (ici un repository en mémoire)
- **Web** : contrôleurs REST / DTO d'entrée-sortie

## Structure

```text
src/main/java/com/example/cleanarchdemo
├── domain
│   └── Task.java
├── application
│   ├── port
│   │   └── TaskRepository.java
│   └── usecase
│       ├── CreateTaskUseCase.java
│       └── ListTasksUseCase.java
├── infrastructure
│   └── persistence
│       └── InMemoryTaskRepository.java
└── web
    ├── TaskController.java
    ├── CreateTaskRequest.java
    └── TaskResponse.java
```

## Règle de dépendance (Clean Architecture)

Les dépendances vont vers l'intérieur :

- `web` dépend de `application`
- `infrastructure` dépend de `application`
- `application` dépend de `domain`
- `domain` ne dépend de rien (ni Spring, ni DB)

## Lancer le projet

Pré-requis :

- Java 25
- Maven 3.9+

Commandes :

```bash
mvn spring-boot:run
```

## Tester l'API

Créer une tâche :

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Comprendre la clean architecture"}'
```

Lister les tâches :

```bash
curl http://localhost:8080/api/tasks
```

## Comment expliquer ce projet

1. **Le domaine (`Task`)** contient la logique métier (ex: titre obligatoire).
2. **Le cas d'usage** orchestre l'action (créer/lister une tâche).
3. **Le port (`TaskRepository`)** définit un contrat, sans détail technique.
4. **L'adapter infrastructure (`InMemoryTaskRepository`)** réalise ce contrat.
5. **Le contrôleur REST** convertit HTTP ↔ cas d'usage ↔ DTO.

Ce mini-projet est volontairement simple pour se concentrer sur les flux de dépendances et la lisibilité de l'architecture.
