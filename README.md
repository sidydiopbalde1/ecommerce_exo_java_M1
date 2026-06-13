
# E-commerce Refactoring Extreme

## Contexte

L'ancien système de réception de stock était fortement couplé. Une seule classe (`WarehouseManager`) gérait simultanément :

1. La mise à jour du stock.
2. La mise à jour du catalogue.
3. L'envoi des notifications SMS.

Cette conception violait plusieurs principes de conception logicielle :

- Faible cohésion
- Fort couplage
- Principe de responsabilité unique (SRP)
- Principe d'inversion de dépendance (DIP)
- Séparation des domaines métier

Une panne du service SMS empêchait la mise à jour du stock, paralysant toute l'application.

## Objectif du Refactoring

Réarchitecturer le système afin de :

- Séparer les responsabilités métier.
- Réduire le couplage entre les modules.
- Améliorer la résilience du système.
- Respecter une architecture Package by Feature.
- Empêcher les fuites d'entités entre modules.


## Architecture

src/
└── com/
    └── ecommerce/
        ├── inventory/
        │   ├── StockReceived.java
        │   ├── CatalogPort.java
        │   ├── NotificationPort.java
        │   ├── Product.java
        │   ├── InventoryRepository.java
        │   ├── InventoryService.java
        │   └── InventoryFacade.java
        │
        ├── catalog/
        │   └── CatalogService.java
        │
        ├── notifications/
        │   └── SmsNotificationService.java
        │
        └── Main.java

## Principes appliqués

### Package by Feature

Le système est découpé en fonctionnalités métier :

- Inventory
- Catalog
- Notifications

Chaque module possède ses propres responsabilités.

### Haute Cohésion

- Inventory gère uniquement le stock.
- Catalog gère uniquement la disponibilité des produits.
- Notifications gère uniquement les alertes.


### Faible Couplage

Le module Inventory ne dépend pas directement de Catalog ni de Notifications.

Il dépend uniquement de deux contrats :

CatalogPort
NotificationPort

### Inversion de Dépendance (DIP)

Inventory définit les interfaces dont il a besoin :

CatalogPort
NotificationPort


Les modules Catalog et Notifications fournissent leurs implémentations.

Ainsi :

Inventory
      ↓
    Ports
      ↑
Catalog   Notifications


Les dépendances sont inversées et les modules restent indépendants.



### Zéro Entity Leak

Les entités internes (`Product`) ne traversent jamais les frontières des packages.

La communication entre modules utilise uniquement le record immutable :

StockReceived:

Cela garantit :

- Encapsulation
- Faible couplage
- Indépendance des modules



## Résilience

Une panne du système de notifications ne bloque plus la réception du stock.

Avant :


SMS KO
↓
Exception
↓
Transaction annulée
↓
Stock non mis à jour:

Après :

Stock mis à jour
↓
Catalogue mis à jour
↓
Tentative de notification
↓
Échec SMS isolé
↓
Application toujours opérationnelle

Le système est donc plus robuste et tolérant aux pannes externes.

Test	Entrée	Résultat attendu
Cas normal	P001, 20	Stock + Catalogue + SMS
Quantité négative	P001, -5	Exception
Produit inexistant	P100, 10	Exception
Panne SMS	RuntimeException	Stock mis à jour malgré l'erreur
Plusieurs réceptions	P001, 20 puis 10	Stock = 30