# Premier chatbot avec Spring Boot et Spring AI

Petit chatbot Web qui envoie une question à un modèle de langage et affiche sa réponse. Il fournit une page Web (`/`) et une API REST (`POST /api/chat`). Il n'a ni historique persistant, ni outils, ni RAG : le périmètre reste celui d'un premier appel à un LLM.

## Versions

- Java 21
- Spring Boot 4.2.0
- Spring AI 2.1.0
- Maven 3.9+

Spring AI 2.1.0 est aligné sur Spring Boot 4.2. Les versions changent rapidement; avant la session, confirmer qu'elles restent compatibles avec l'environnement du laboratoire.

## Prérequis

1. Installer un JDK 21 et Maven 3.9 ou plus récent.
2. Choisir un fournisseur de modèle et configurer l'authentification correspondante.
3. Ne jamais enregistrer de clé ou de secret dans le dépôt Git ou dans le code du navigateur.

## Configuration locale avec `.env`

Le dépôt contient un fichier `.env.exemple` qui nomme les variables disponibles. Copiez-le en `.env`, puis ajoutez vos clés dans `.env` :

```bash
cp .env.exemple .env
```

Le fichier `.env` est ignoré par Git. Spring Boot ne charge pas automatiquement un fichier `.env`; dans macOS ou Linux, chargez-le dans le terminal avant de lancer l'application :

```bash
set -a
source .env
set +a
mvn spring-boot:run
```

Dans PowerShell, définissez les variables nécessaires dans la session avant de lancer `mvn spring-boot:run`, ou utilisez un outil local qui charge les fichiers dotenv. N'envoyez jamais le fichier `.env` dans Git.

## Option Google Cloud / Vertex AI

Le projet est configuré pour utiliser Google GenAI via Vertex AI par défaut. Il faut un projet Google Cloud où l'API appropriée est activée, des autorisations IAM adéquates, la facturation et les quotas requis, et des identifiants Application Default Credentials (ADC). Un crédit éducatif ne garantit pas automatiquement l'accès à chaque modèle ou région.

Exemple de configuration locale avec `gcloud` :

```bash
gcloud auth application-default login
gcloud config set project VOTRE_PROJECT_ID
export GOOGLE_CLOUD_PROJECT=VOTRE_PROJECT_ID
export GOOGLE_CLOUD_LOCATION=us-central1
```

Puis lancer l'application :

```bash
mvn spring-boot:run
```

Ouvrir [http://localhost:8080](http://localhost:8080).

Le projet utilise `gemini-3.5-flash-lite` comme valeur initiale d'exemple pour Gemini Developer API. Vérifier avant le cours le modèle et la région disponibles pour le projet, ainsi que les conditions et quotas associés aux crédits éducatifs. Pour OpenAI, la valeur initiale est `gpt-6-luna`; les deux noms peuvent être remplacés dans `.env`.

## Option OpenAI

Si Google Cloud n'est pas encore prêt et qu'une clé OpenAI est disponible, l'application accepte aussi ce fournisseur :

```bash
export AI_CHAT_PROVIDER=openai
export OPENAI_API_KEY=VOTRE_CLE
mvn spring-boot:run
```

Le code du contrôleur reste le même : Spring AI expose le même `ChatClient` pour les deux fournisseurs. L'application sélectionne le fournisseur par la propriété `spring.ai.model.chat`.

## API REST

```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"message":"Explique les API REST en deux phrases."}'
```

Exemple de réponse :

```json
{"answer":"..."}
```

L'API limite la question à 4 000 caractères. La validation protège le contrat d'entrée, mais ne valide pas la justesse de la réponse du modèle.

## Activités de laboratoire

1. Lancer l'application et poser une question dans l'interface.
2. Modifier l'instruction système dans `ChatController` et comparer les réponses.
3. Envoyer une entrée vide et une entrée trop longue; observer la validation.
4. Essayer une question qui demande une information récente. Discuter de ce que le modèle peut réellement savoir sans accès à un outil.
5. Si les deux accès aux fournisseurs sont disponibles, passer de Google à OpenAI en ne changeant que la configuration.

## Architecture

```text
Navigateur → POST /api/chat → ChatController → ChatService → Spring AI ChatClient
                                                             → fournisseur LLM
Navigateur ← réponse JSON ← ChatController ← ChatService ← réponse du modèle
```

## Limites connues du prototype

- aucune mémoire : chaque appel est isolé;
- aucune base de connaissances ou recherche Web;
- aucune capacité d'action ou de fonction;
- pas de mécanisme d'authentification utilisateur;
- les erreurs du fournisseur sont renvoyées sous une réponse générique;
- toute réponse du LLM doit être considérée comme non vérifiée.

## Références

- [Spring AI — démarrage et dépendances](https://docs.spring.io/spring-ai/reference/getting-started.html)
- [Spring AI — Google GenAI Chat et Vertex AI](https://docs.spring.io/spring-ai/reference/api/chat/google-genai-chat.html)
- [Spring AI — OpenAI Chat](https://docs.spring.io/spring-ai/reference/api/chat/openai-chat.html)
- [Google Cloud — identifiants Application Default Credentials](https://cloud.google.com/docs/authentication/application-default-credentials)
- [Spring AI 2.1.0 — compatibilité avec Spring Boot 4.2](https://spring.io/blog/2026/11/20/spring-ai-2-1-0-GA-available-now/)
