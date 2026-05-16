=================================================================
TP2 : Consommation d'un Web Service REST avec Retrofit
REPONSES AUX QUESTIONS
=================================================================

Question 1: Quel est l'avantage principal de Retrofit par rapport à la méthode HttpURLConnection utilisée dans le TP 1 ?
---
Retrofit est beaucoup plus simple et puissant que HttpURLConnection :
- Code plus court et lisible
- Gestion automatique du JSON (parsing avec Gson)
- Gestion d'erreurs plus facile
- Support natif des Coroutines (asynchrone moderne)
- Meilleure performance et moins de code boilerplate
- Recommandé pour les applications professionnelles

---

Question 2: À quoi sert précisément le GsonConverterFactory ajouté lors de la configuration de Retrofit ?
---
GsonConverterFactory convertit automatiquement :
- Les réponses JSON reçues du serveur en objets Kotlin/Java
- Les objets Kotlin en JSON à envoyer au serveur
Gson lit le JSON et le mappe automatiquement sur les propriétés de la data class User.
Sans GsonConverterFactory, on devrait parser le JSON manuellement (comme dans le TP1).

---

Question 3: Pourquoi utiliser des fonctions suspendues (suspend fun) et des Coroutines au lieu des Threads classiques pour les appels réseau ?
---
Les Coroutines sont meilleures que les Threads classiques parce que :
- Plus légères en mémoire (on peut avoir des milliers de coroutines)
- Syntaxe plus simple et lisible
- Gestion automatique du contexte (IO, Main)
- Moins de risques d'erreurs
- Meilleure intégration avec Android et Kotlin moderne
- Les Threads gelent l'interface graphique s'ils ne sont pas gérés correctement
- Les Coroutines évitent les callbacks imbriqués (callback hell)

---

Question 4: Que contient l'objet Response retourné par Retrofit (méthodes utiles, informations) ?
---
L'objet Response<T> contient :
- isSuccessful : booléen (true si code 200-299)
- code() : le code HTTP (200, 404, 500, etc.)
- message() : le message HTTP ("OK", "Not Found", etc.)
- body() : les données JSON parsées (dans notre cas List<User>)
- errorBody() : le message d'erreur si la requête a échoué
- headers() : les en-têtes de la réponse

Exemple d'utilisation :
if (response.isSuccessful) {
    val users = response.body() ?: emptyList()
} else {
    val error = response.message()
}

=================================================================