================================================================
TP4 — RÉPONSES AUX QUESTIONS
Application Android Sécurisée en Kotlin
Volley · OkHttp · Retrofit
================================================================

----------------------------------------------------------------
PARTIE 1 — Création du projet Android
----------------------------------------------------------------

Q : Pourquoi faut-il ajouter <uses-permission android:name="android.permission.INTERNET" />
dans le fichier AndroidManifest.xml ?

R : Android applique un modèle de permissions stricte. Toute application qui
veut accéder au réseau (Internet) doit déclarer explicitement cette intention
dans son manifeste. Sans cette ligne, le système Android bloquera toutes
les requêtes réseau de l'application, peu importe la librairie utilisée
(Volley, OkHttp ou Retrofit). C'est une mesure de sécurité pour informer
l'utilisateur et le système des capacités réseau de l'application.


----------------------------------------------------------------
PARTIE 2 — Interface Utilisateur
----------------------------------------------------------------

Q : À quoi sert le ScrollView dans le layout ?

R : Le ScrollView permet de faire défiler verticalement un contenu qui dépasse
la hauteur de l'écran. Sans lui, le TextView affichant les résultats de
l'API serait coupé si la liste est plus longue que l'écran.

Q : Quelle est la différence entre ScrollView + TextView et RecyclerView ?

R : - ScrollView + TextView : charge TOUT le contenu en mémoire d'un coup.
Simple à mettre en place mais très inefficace pour de grandes listes
(ex : 100 posts chargés tous en même temps).

    - RecyclerView : n'affiche que les éléments VISIBLES à l'écran et "recycle"
      les vues lors du scroll (d'où son nom). Bien plus performant pour les
      longues listes. C'est la solution recommandée en production Android.


----------------------------------------------------------------
PARTIE 3 — Consommation API avec Volley
----------------------------------------------------------------

Q : Comment fonctionne Volley ?

R : Volley gère une file de requêtes (RequestQueue). Quand on ajoute une requête
à cette file, Volley l'exécute en arrière-plan sur un thread séparé, puis
retourne le résultat sur le thread principal via des callbacks :
- { response -> ... } : appelé en cas de succès (code HTTP 2xx).
- { error -> ... }    : appelé en cas d'erreur réseau ou serveur.

Q : Que retourne StringRequest ?

R : StringRequest retourne la réponse brute de l'API sous forme de String.
C'est donc au développeur de parser manuellement cette chaîne en JSON
(via JSONArray ou JSONObject) pour en extraire les données.

Q : Pourquoi créer une nouvelle RequestQueue à chaque appel n'est-il pas optimal ?

R : Créer un Volley.newRequestQueue() à chaque appel gaspille des ressources
(threads, mémoire). La bonne pratique est de créer la queue une seule fois
dans l'application (Singleton) et de la réutiliser. Exemple :
val queue = Volley.newRequestQueue(applicationContext)  → dans Application class.


----------------------------------------------------------------
PARTIE 4 — Consommation API avec OkHttp
----------------------------------------------------------------

Q : Pourquoi utilise-t-on runOnUiThread dans les callbacks OkHttp ?

R : OkHttp exécute les requêtes sur un thread secondaire (background thread),
pas sur le thread principal (UI Thread). Or, en Android, SEUL le thread
principal est autorisé à modifier les composants de l'interface (TextView,
RecyclerView, etc.). Si on tente de modifier l'UI depuis un autre thread,
l'application plante avec une CalledFromWrongThreadException.
runOnUiThread() permet de "revenir" sur le thread principal pour effectuer
les modifications d'interface en toute sécurité.

Q : À quoi servent les timeouts connectTimeout et readTimeout ?

R : - connectTimeout(10s) : durée maximale pour établir la connexion au serveur.
Si le serveur ne répond pas en 10 secondes, la requête échoue.

    - readTimeout(15s) : durée maximale pour lire la réponse une fois connecté.
      Si le serveur est lent à envoyer les données, la requête échoue après 15s.

    - writeTimeout(15s) : durée maximale pour envoyer les données (utile pour POST).

    Sans timeout, une requête vers un serveur qui ne répond pas pourrait bloquer
    indéfiniment l'application (mauvaise expérience utilisateur).

Q : Quelle est la différence entre OkHttp et Volley ?

R : - Volley : librairie Google, simple d'utilisation, gère automatiquement le
retour sur l'UI thread. Idéal pour des requêtes simples.

    - OkHttp : librairie Square (auteurs de Retrofit), plus bas niveau, plus
      de contrôle (intercepteurs, certificats SSL, cache personnalisé). Nécessite
      runOnUiThread manuellement. Utilisé comme base par Retrofit.


----------------------------------------------------------------
PARTIE 5 — Consommation API avec Retrofit
----------------------------------------------------------------

Q : Qu'est-ce qu'une data class en Kotlin ?

R : Une data class est une classe spéciale en Kotlin optimisée pour contenir
des données. Elle génère automatiquement :
- equals() et hashCode() pour comparer les objets
- toString() pour afficher les valeurs
- copy() pour créer des copies modifiées
Exemple : data class Post(val id: Int, val title: String)

Q : Que fait GsonConverterFactory dans RetrofitClient ?

R : GsonConverterFactory est un convertisseur qui traduit automatiquement :
- JSON → objet Kotlin (désérialisation) lors de la réception d'une réponse
- Objet Kotlin → JSON (sérialisation) lors de l'envoi d'une requête POST
Sans lui, Retrofit ne saurait pas comment convertir la réponse JSON en
objets Post. On n'a plus besoin de parser manuellement le JSON.

Q : Pourquoi utilise-t-on "object" pour RetrofitClient ?

R : Le mot-clé "object" en Kotlin crée un Singleton : une seule et unique
instance de la classe dans toute l'application. C'est important pour
RetrofitClient car créer plusieurs instances de Retrofit serait coûteux
en mémoire. Le lazy permet en plus de ne créer l'instance que lors
du premier accès (initialisation paresseuse).

Q : Quelle est la différence entre Call<List<Post>> et StringRequest ?

R : - StringRequest (Volley) retourne une String brute → parsing manuel requis.
- Call<List<Post>> (Retrofit) retourne directement une liste d'objets Post
Kotlin, prête à l'emploi. Retrofit + Gson gèrent tout le parsing.
C'est ce qu'on appelle "type-safe" : le type de retour est connu à la
compilation, ce qui réduit les erreurs.

Q : Comment fonctionne l'annotation @GET("posts") ?

R : L'annotation @GET indique à Retrofit que cette méthode doit effectuer
une requête HTTP GET. Le chemin "posts" est relatif à la BASE_URL définie
dans RetrofitClient. L'URL complète devient donc :
https://jsonplaceholder.typicode.com/ + posts = https://jsonplaceholder.typicode.com/posts

Q : Que se passe-t-il dans onResponse et onFailure ?

R : - onResponse : appelé quand le serveur répond (même en cas d'erreur HTTP).
Il faut vérifier response.isSuccessful (code entre 200 et 299).
response.body() contient les données désérialisées.

    - onFailure : appelé en cas d'échec réseau (pas de connexion, timeout,
      erreur SSL). Le paramètre Throwable contient le message d'erreur.


----------------------------------------------------------------
PARTIE 6 — RecyclerView
----------------------------------------------------------------

Q : Quel est le rôle du ViewHolder dans le pattern RecyclerView ?

R : Le ViewHolder est un conteneur qui "retient" les références aux vues d'un
item (txtTitle, txtBody). Sans ViewHolder, Android appellerait
findViewById() à chaque scroll pour chaque item → très lent.
Avec ViewHolder, les références sont sauvegardées une fois, et RecyclerView
"recycle" ces conteneurs pour de nouveaux items lors du scroll.

Q : Que fait LinearLayoutManager ?

R : LinearLayoutManager organise les items du RecyclerView en liste verticale
(par défaut) ou horizontale. C'est l'équivalent d'un "gestionnaire de
disposition" pour la liste. Il existe aussi GridLayoutManager (grille) et
StaggeredGridLayoutManager (grille décalée).

Q : Pourquoi passer une lambda onItemClick dans l'adapter ?

R : Passer une lambda permet de séparer les responsabilités :
- L'adapter gère uniquement l'affichage des données.
- La logique de navigation (ouvrir DetailActivity) reste dans MainActivity.
C'est un principe de Clean Architecture : chaque classe a une seule responsabilité.


----------------------------------------------------------------
PARTIE 7 — Bonnes pratiques de sécurité
----------------------------------------------------------------

Q : Pourquoi utiliser HTTPS et pas HTTP ?

R : HTTPS chiffre les communications entre l'application et le serveur (TLS/SSL).
HTTP envoie les données en clair → n'importe qui sur le même réseau peut
lire les données (attaque "man-in-the-middle"). Android depuis API 28
bloque même les requêtes HTTP en clair par défaut (cleartext traffic).

Q : Pourquoi ne jamais stocker de données sensibles en clair ?

R : Sur Android, les fichiers stockés peuvent être accessibles sur des appareils
rootés ou via des backups ADB. Les informations sensibles (tokens, mots de
passe, données personnelles) doivent être chiffrées avec EncryptedSharedPreferences
ou la bibliothèque Android Keystore.

Q : Pourquoi toujours gérer onFailure et vérifier response.isSuccessful ?

R : - Sans gestion de onFailure : si le réseau est coupé, l'application plante
silencieusement ou reste bloquée.
- Sans vérification de isSuccessful : un code 404 ou 500 retourne quand même
dans onResponse mais avec un corps vide/null → NullPointerException si
on ne vérifie pas.


----------------------------------------------------------------
PARTIE 8 — Comparaison des librairies
----------------------------------------------------------------

Q : Quelle librairie choisir et pourquoi ?

R : Pour une nouvelle application professionnelle → Retrofit.
Raisons :
1. Type-safe : le compilateur vérifie les types, moins d'erreurs runtime.
2. Parsing automatique : pas besoin de parser manuellement le JSON.
3. Code lisible : les endpoints sont dans une interface claire (ApiService).
4. Communauté massive : documentation abondante, nombreux exemples.
5. Intégration avec Coroutines Kotlin : supporte suspend functions.

    Volley : acceptable pour des projets simples ou legacy Google.
    OkHttp : utile quand on a besoin d'un contrôle fin (certificats, intercepteurs),
             ou comme client HTTP de bas niveau pour Retrofit.


----------------------------------------------------------------
MINI-PROJET FINAL — Questions bonus
----------------------------------------------------------------

Q : Comment passer des données entre MainActivity et DetailActivity ?

R : Via l'objet Intent et ses méthodes putExtra() / getExtra() :
- Envoi (MainActivity) :
intent.putExtra("post_title", post.title)
- Réception (DetailActivity) :
val title = intent.getStringExtra("post_title")
Pour des objets complexes, on utilise Serializable, Parcelable,
ou on passe uniquement l'ID et on refait un appel API dans DetailActivity.

Q : Comment afficher un indicateur de chargement (ProgressBar) ?

R : - Avant la requête : progressBar.visibility = View.VISIBLE
- Dans onResponse ET onFailure : progressBar.visibility = View.GONE
Il est crucial de le cacher dans les DEUX callbacks, sinon la ProgressBar
reste visible en cas d'erreur.

Q : Qu'est-ce que le lazy initialization avec "by lazy" ?

R : "by lazy" en Kotlin crée un objet uniquement lors de son premier accès.
Avantage : si l'objet n'est jamais utilisé, il n'est jamais créé
(économie de mémoire et de temps de démarrage).
Exemple : val retrofit by lazy { Retrofit.Builder()... } → l'instance
Retrofit n'est créée que lors du premier appel à RetrofitClient.apiService.


================================================================
FIN DES RÉPONSES
================================================================