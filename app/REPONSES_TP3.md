=================================================================
TP3 : Consommation d'un Web Service REST avec Volley
REPONSES AUX QUESTIONS
=================================================================

Question 1: Quelle est la différence principale entre Volley et Retrofit au niveau de la création des modèles de données ?
---
Volley :
- Pas de modèles de données obligatoires
- Parse le JSON manuellement avec JSONObject
- Plus de code pour extraire les données

Retrofit :
- Utilise des data classes (modèles de données)
- Parsing automatique du JSON avec Gson
- Code plus court et type-safe

Volley est plus flexible mais moins structuré.
Retrofit force une architecture meilleure avec des modèles.

---

Question 2: À quoi sert la RequestQueue dans l'architecture de Volley ?
---
La RequestQueue :
- Gère une file d'attente de requêtes HTTP
- Exécute les requêtes en arrière-plan automatiquement
- Gère plusieurs threads pour les requêtes réseau
- Permet d'ajouter plusieurs requêtes et les exécute dans l'ordre
- Évite les blocages du thread principal
- Centralise la gestion des requêtes

Sans RequestQueue, il faudrait gérer manuellement les threads (comme avec HttpURLConnection).

---

Question 3: Est-il nécessaire d'utiliser des Threads, des Handlers ou des Coroutines manuellement avec Volley pour mettre à jour l'interface graphique ? Pourquoi ?
---
NON, ce n'est pas nécessaire !

Volley gère automatiquement :
- Les requêtes réseau en arrière-plan (dans un thread séparé)
- Le retour sur le Main Thread pour mettre à jour l'UI

Les callbacks (success et error) s'exécutent déjà sur le Main Thread.

Donc on peut directement faire :
textView.text = result

Sans avoir besoin de :
- Threads manuels
- Handlers
- Coroutines
- runOnUiThread()

C'est l'avantage principal de Volley : la simplicité !

=================================================================