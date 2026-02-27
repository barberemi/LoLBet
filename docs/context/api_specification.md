# Spécifications API - LoLBet

## Vue d'Ensemble

L'API LoLBet fournit l'accès aux données de paris sportifs pour League of Legends, incluant les matchs en direct, les statistiques d'équipe, et la gestion des paris utilisateur.

## Configuration de Base

### Base URL
```
Production: https://api.lolbet.com/v1/
Staging: https://staging-api.lolbet.com/v1/
Développement: https://dev-api.lolbet.com/v1/
```

### Headers Requis
```http
Content-Type: application/json
Accept: application/json
Authorization: Bearer {api_key}
X-App-Version: {version_de_l_app}
X-Device-Id: {identifiant_unique_appareil}
```

### Authentication

**OAuth 2.0 Flow:**
```
POST /auth/token
Content-Type: application/x-www-form-urlencoded

grant_type=password&username={email}&password={password}&client_id={client_id}&client_secret={client_secret}

Réponse:
{
  "access_token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "token_type": "bearer",
  "expires_in": 3600,
  "refresh_token": "def50200...",
  "scope": "read write"
}
```

**Refresh Token:**
```
POST /auth/token
Content-Type: application/x-www-form-urlencoded

grant_type=refresh_token&refresh_token={refresh_token}&client_id={client_id}
```

## Endpoints Principaux

### 1. Matchs

#### Récupérer les matchs en direct
```http
GET /matches/live

Paramètres:
- region: String (optional) - Filtrer par région (EU, NA, KR, etc.)
- tournament: String (optional) - Filtrer par tournoi
- limit: Int (optional, default=50) - Nombre de résultats

Réponse:
{
  "data": [
    {
      "id": "match_12345",
      "team1": {
        "id": "team_101",
        "name": "G2 Esports",
        "logo": "https://.../g2_logo.png",
        "current_odds": 1.85
      },
      "team2": {
        "id": "team_102",
        "name": "Fnatic",
        "logo": "https://.../fnatic_logo.png",
        "current_odds": 2.10
      },
      "tournament": "LEC Summer 2023",
      "start_time": "2023-11-15T18:00:00Z",
      "status": "live",
      "current_score": "1-0",
      "stream_url": "https://twitch.tv/lec",
      "stats": {
        "team1_win_rate": 0.65,
        "team2_win_rate": 0.35,
        "average_kills": 22.5
      }
    }
  ],
  "meta": {
    "count": 5,
    "last_updated": "2023-11-15T17:55:00Z"
  }
}
```

#### Récupérer les détails d'un match
```http
GET /matches/{match_id}

Réponse:
{
  "id": "match_12345",
  "team1": {
    "id": "team_101",
    "name": "G2 Esports",
    "players": [
      {
        "id": "player_1",
        "name": "Caps",
        "role": "mid",
        "champion": "Ahri",
        "stats": {
          "kda": "3.5/2.1/7.2",
          "cs_per_min": 8.5
        }
      }
    ],
    "recent_form": "WWLLW",
    "head_to_head": {
      "wins": 8,
      "losses": 5
    }
  },
  "team2": {...},
  "odds_history": [
    {
      "timestamp": "2023-11-15T16:00:00Z",
      "team1_odds": 1.90,
      "team2_odds": 2.05
    }
  ],
  "live_events": [
    {
      "time": "15:22",
      "type": "kill",
      "description": "Caps (Ahri) a tué Humanoid (Orianna)",
      "team": "team1"
    }
  ]
}
```

### 2. Paris

#### Placer un pari
```http
POST /bets

Body:
{
  "match_id": "match_12345",
  "team_id": "team_101",
  "amount": 50.00,
  "odds": 1.85,
  "type": "match_winner",
  "handicap": null
}

Réponse:
{
  "id": "bet_67890",
  "user_id": "user_42",
  "match_id": "match_12345",
  "team_id": "team_101",
  "amount": 50.00,
  "odds": 1.85,
  "potential_payout": 92.50,
  "status": "pending",
  "type": "match_winner",
  "timestamp": "2023-11-15T17:30:00Z",
  "settled_at": null
}
```

#### Récupérer l'historique des paris
```http
GET /bets/history

Paramètres:
- status: String (optional) - Filtrer par statut (pending, won, lost, canceled)
- limit: Int (optional, default=20)
- offset: Int (optional, default=0)
- from: Date (optional) - Date de début
- to: Date (optional) - Date de fin

Réponse:
{
  "data": [
    {
      "id": "bet_67890",
      "match": {
        "id": "match_12345",
        "team1": "G2 Esports",
        "team2": "Fnatic",
        "result": "team1"
      },
      "team_bet": "G2 Esports",
      "amount": 50.00,
      "odds": 1.85,
      "payout": 92.50,
      "status": "won",
      "type": "match_winner",
      "placed_at": "2023-11-15T17:30:00Z",
      "settled_at": "2023-11-15T19:15:00Z"
    }
  ],
  "meta": {
    "total": 42,
    "returned": 20,
    "profit_loss": 125.50
  }
}
```

### 3. Équipes

#### Récupérer les informations d'une équipe
```http
GET /teams/{team_id}

Réponse:
{
  "id": "team_101",
  "name": "G2 Esports",
  "region": "EU",
  "logo": "https://.../g2_logo.png",
  "players": [
    {
      "id": "player_1",
      "name": "Caps",
      "role": "mid",
      "join_date": "2019-01-15"
    }
  ],
  "stats": {
    "win_rate": 0.68,
    "recent_form": "WWLWL",
    "average_game_time": "34:22",
    "tournament_wins": 12
  },
  "upcoming_matches": [
    {
      "match_id": "match_12345",
      "opponent": "Fnatic",
      "tournament": "LEC Summer",
      "date": "2023-11-15T18:00:00Z"
    }
  ]
}
```

#### Récupérer les statistiques d'affrontement
```http
GET /teams/{team1_id}/vs/{team2_id}

Réponse:
{
  "team1": {
    "id": "team_101",
    "name": "G2 Esports",
    "wins": 15,
    "losses": 8
  },
  "team2": {
    "id": "team_102",
    "name": "Fnatic",
    "wins": 8,
    "losses": 15
  },
  "recent_matches": [
    {
      "match_id": "match_54321",
      "date": "2023-10-20",
      "winner": "team1",
      "score": "2-1",
      "tournament": "LEC Summer Playoffs"
    }
  ],
  "stats": {
    "team1_win_rate": 0.65,
    "average_kills_team1": 18.2,
    "average_kills_team2": 14.8
  }
}
```

### 4. Utilisateurs

#### Récupérer le profil utilisateur
```http
GET /users/me

Réponse:
{
  "id": "user_42",
  "email": "user@example.com",
  "username": "LoLBetPro",
  "first_name": "John",
  "last_name": "Doe",
  "balance": 250.50,
  "currency": "EUR",
  "join_date": "2023-01-15T10:30:00Z",
  "stats": {
    "total_bets": 42,
    "win_rate": 0.58,
    "total_profit": 125.50,
    "favorite_team": "G2 Esports"
  },
  "preferences": {
    "notifications": true,
    "dark_mode": true,
    "language": "fr"
  }
}
```

#### Mettre à jour le profil
```http
PATCH /users/me

Body:
{
  "first_name": "Jean",
  "last_name": "Dupont",
  "preferences": {
    "notifications": false,
    "language": "fr"
  }
}
```

## WebSocket API (Temps Réel)

### Connexion
```
wss://api.lolbet.com/ws
Headers:
Authorization: Bearer {api_key}
```

### Messages

#### Abonnement aux matchs en direct
```json
{
  "type": "subscribe",
  "channel": "matches:live",
  "match_ids": ["match_12345", "match_67890"]
}
```

#### Mise à jour des cotes
```json
{
  "type": "odds_update",
  "match_id": "match_12345",
  "team1_odds": 1.90,
  "team2_odds": 2.05,
  "timestamp": "2023-11-15T18:05:22Z"
}
```

#### Événement en direct
```json
{
  "type": "live_event",
  "match_id": "match_12345",
  "event": {
    "time": "18:22",
    "type": "kill",
    "player": "Caps",
    "champion": "Ahri",
    "victim": "Humanoid",
    "team": "team1"
  }
}
```

#### Résultat du match
```json
{
  "type": "match_result",
  "match_id": "match_12345",
  "winner": "team1",
  "score": "2-1",
  "duration": "38:45"
}
```

## Gestion des Erreurs

### Codes d'Erreur HTTP

| Code | Description | Solution |
|------|-------------|----------|
| 400 | Bad Request | Vérifier les paramètres de la requête |
| 401 | Unauthorized | Rafraîchir le token ou se reconnecter |
| 403 | Forbidden | Vérifier les permissions |
| 404 | Not Found | La ressource n'existe pas |
| 429 | Too Many Requests | Attendre avant de réessayer |
| 500 | Internal Server Error | Réessayer plus tard |

### Format des Erreurs
```json
{
  "error": {
    "code": "invalid_parameters",
    "message": "Le paramètre 'match_id' est requis",
    "details": {
      "match_id": "Ce champ est obligatoire"
    },
    "timestamp": "2023-11-15T18:10:00Z",
    "request_id": "req_abc123"
  }
}
```

## Pagination

Pour les endpoints qui retournent des listes, la pagination est supportée:

```http
GET /bets/history?limit=20&offset=40
```

Réponse:
```json
{
  "data": [...],
  "pagination": {
    "total": 125,
    "limit": 20,
    "offset": 40,
    "next_offset": 60,
    "prev_offset": 20
  }
}
```

## Rate Limiting

- **Limite**: 100 requêtes par minute par IP
- **Header**: `X-RateLimit-Remaining: 85`
- **Réinitialisation**: Toutes les minutes à HH:00

## Versioning

L'API utilise le versioning dans l'URL:
- `/v1/` - Version actuelle
- `/v2/` - Future version (quand elle sera disponible)

Les changements non-rétrocompatibles seront publiés dans une nouvelle version.

## Exemples d'Intégration

### Kotlin (Retrofit)
```kotlin
interface LoLApiService {
    @GET("matches/live")
    suspend fun getLiveMatches(
        @Query("region") region: String? = null,
        @Query("limit") limit: Int = 50
    ): Response<MatchesResponse>
    
    @POST("bets")
    suspend fun placeBet(@Body betRequest: BetRequest): Response<BetResponse>
}

// Utilisation
val apiService = Retrofit.Builder()
    .baseUrl("https://api.lolbet.com/v1/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()
    .create(LoLApiService::class.java)

// Récupérer les matchs en direct
val response = apiService.getLiveMatches(region = "EU")
if (response.isSuccessful) {
    val matches = response.body()?.data
    // Afficher les matchs
} else {
    // Gérer l'erreur
}
```

### JavaScript (Fetch)
```javascript
// Récupérer les matchs en direct
fetch('https://api.lolbet.com/v1/matches/live', {
    headers: {
        'Authorization': 'Bearer ' + apiKey,
        'Content-Type': 'application/json'
    }
})
.then(response => response.json())
.then(data => {
    console.log('Matchs en direct:', data.data);
})
.catch(error => {
    console.error('Erreur:', error);
});

// Placer un pari
fetch('https://api.lolbet.com/v1/bets', {
    method: 'POST',
    headers: {
        'Authorization': 'Bearer ' + apiKey,
        'Content-Type': 'application/json'
    },
    body: JSON.stringify({
        match_id: 'match_12345',
        team_id: 'team_101',
        amount: 50.00,
        odds: 1.85,
        type: 'match_winner'
    })
})
.then(response => response.json())
.then(data => {
    console.log('Pari placé:', data);
});
```

## Bonnes Pratiques

1. **Cache**: Implémentez un cache côté client pour les données statiques
2. **Retry**: Implémentez une logique de retry pour les erreurs temporaires
3. **Pagination**: Utilisez toujours la pagination pour les listes
4. **Sécurité**: Ne stockez jamais les tokens dans le code source
5. **Logging**: Loggez les requêtes/réponses pour le débogage (en développement seulement)
6. **Validation**: Validez toujours les données reçues avant de les utiliser

## Changelog

### v1.2.0 (2023-11-15)
- Ajout du endpoint `/teams/{id}/vs/{id}` pour les statistiques d'affrontement
- Amélioration des données en temps réel via WebSocket
- Ajout du champ `potential_payout` dans la réponse de placement de pari

### v1.1.0 (2023-10-01)
- Ajout du support pour les paris complexes (handicaps)
- Amélioration de la pagination
- Ajout des statistiques détaillées des joueurs

### v1.0.0 (2023-08-15)
- Lancement initial de l'API
- Endpoints de base pour matchs, paris et utilisateurs

## Support

Pour toute question ou problème:
- Email: support@lolbet.com
- Documentation: https://docs.lolbet.com/api
- Statut de l'API: https://status.lolbet.com

---
*Dernière mise à jour: 2023-11-15*
*Version: 1.2.0*
*Contact: api-support@lolbet.com*
