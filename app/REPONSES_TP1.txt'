=================================================================
TP1 : Consommation d'un Web Service REST sous Android
REPONSES AUX QUESTIONS
=================================================================

Question 1: Pourquoi ne faut-il pas faire un appel réseau dans le thread principal ?
---
Parce que les appels réseau prennent du temps (téléchargement des données).
Si on le fait sur le thread principal, l'interface graphique sera gelée et
l'utilisateur aura l'impression que l'app ne répond pas.
C'est pourquoi on utilise un Thread séparé pour les appels réseau.

---

Question 2: Quelle est la différence entre HttpURLConnection et Retrofit ?
---
HttpURLConnection : classe Java standard intégrée, gratuite mais moins pratique
Retrofit : bibliothèque externe créée par Google, plus puissante et recommandée

---

Question 3: Que contient une réponse HTTP ?
---
1. Code de statut (200, 404, 500, etc.)
2. En-têtes (Content-Type, Content-Length, etc.)
3. Corps (les données : JSON, HTML, etc.)

---

Question 4: Qu'est-ce que JSON ?
---
JSON = JavaScript Object Notation
Format léger pour échanger les données en clé-valeur
Exemple : {"name": "Quassim", "email": "quassim@gmail.com"}

---

Question 5: Que se passe-t-il si le serveur ne répond pas ?
---
Une exception est levée, le catch() la capture, et l'app affiche un message d'erreur.
L'application ne s'arrête pas (crash).

=================================================================