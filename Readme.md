# 🏦 Gestion Bancaire — Banking Management Backend

Projet Spring Boot pour la gestion de comptes bancaires avec authentification JWT.

## 🛠️ Technologies utilisées

- **Java 21**
- **Spring Boot 3.2.3**
- **Spring Security + JWT**
- **Spring Data JPA / Hibernate**
- **PostgreSQL**
- **Maven**

## 📋 Fonctionnalités

- ✅ Inscription et connexion des utilisateurs (JWT)
- ✅ Création de comptes bancaires
- ✅ Dépôts et retraits
- ✅ Historique des transactions
- ✅ Sécurisation des routes avec Bearer Token

## 🚀 Installation et lancement

### Prérequis
- Java 21
- Maven
- PostgreSQL

### Configuration

1. Clonez le projet :
```bash
git clone https://github.com/Oushhg/Project_banking-backend.git
cd gestion-bancaire
```

2. Créez un fichier `.env` à partir du template :
```bash
cp .env.example .env
```

3. Remplissez vos informations dans `.env` :
```
DB_USERNAME=postgres
DB_PASSWORD=votre_mot_de_passe
```

4. Configurez `application.properties` avec votre base de données.

5. Lancez l'application :
```bash
mvn spring-boot:run
```

## 📡 API Endpoints

### Authentification
| Méthode | Route | Description |
|---------|-------|-------------|
| POST | `/api/auth/register` | Inscription |
| POST | `/api/auth/login` | Connexion |

### Comptes
| Méthode | Route | Description |
|---------|-------|-------------|
| POST | `/api/accounts` | Créer un compte |
| GET | `/api/accounts` | Voir mes comptes |
| GET | `/api/accounts/{id}` | Voir un compte |
| GET | `/api/accounts/{id}/balance` | Voir le solde |

### Transactions
| Méthode | Route | Description |
|---------|-------|-------------|
| POST | `/api/accounts/{id}/transactions/deposit` | Dépôt |
| POST | `/api/accounts/{id}/transactions/withdraw` | Retrait |
| GET | `/api/accounts/{id}/transactions` | Historique |

## 👤 Auteur

**Oussama** — Projet réalisé avec Spring Boot
