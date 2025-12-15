### Hotel Reservation System
# Description

Ce projet implémente un système simplifié de réservation d'hôtel en Java.
Il gère trois entités principales : Users, Rooms et Bookings.

# Fonctionnalités principales :

Créer et mettre à jour des rooms (setRoom)

Créer des utilisateurs (setUser)

Réserver des rooms si disponible et si l'utilisateur a assez de solde (bookRoom)

Afficher toutes les rooms et bookings (printAll)

Afficher tous les utilisateurs (printAllUsers)

Gestion des exceptions pour les cas invalides (dates, balance insuffisante, room indisponible, etc.)

hotel-reservation-system
├── src
│   ├── main
│   │   └── java
│   │       └── ma
│   │           └── skypay
│   │               └── reservation
│   │                   ├── enums
│   │                   │   └── RoomType.java
│   │                   ├── exception
│   │                   │   ├── InvalidDateException.java
│   │                   │   ├── InsufficientBalanceException.java
│   │                   │   ├── RoomNotAvailableException.java
│   │                   │   ├── RoomAlreadyExistException.java
│   │                   │   └── UserAlreadyExistException.java
│   │                   ├── model
│   │                   │   ├── Booking.java
│   │                   │   ├── Room.java
│   │                   │   └── Users.java
│   │                   └── service
│   │                       └── Service.java
│   └── test
│       └── java
│           └── ma
│               └── skypay
│                   └── reservation
│                       └── ServiceTest.java
├── pom.xml
└── README.md

# Installation et Exécution

## Cloner le repository :

git clone <lien-du-repo>
cd hotel-reservation-system

## Compiler le projet avec Maven :
mvn clean compile

## Exécuter la classe Main :
mvn exec:java -Dexec.mainClass="ma.skypay.reservation.Main"
