# Démarrer avec Gemini API et Spring AI

Ce guide montre comment obtenir une clé Gemini API dans Google AI Studio et l’utiliser avec le projet de cours `projet-chatbot-spring-ai`.

Le parcours **Free Tier** permet normalement de faire des appels API sans créer de compte de facturation Google Cloud. L’accès gratuit dépend toutefois des modèles disponibles, de la région, de l’admissibilité du compte et des quotas en vigueur. Vérifiez les limites affichées dans AI Studio avant une activité en classe. Les quotas changent et sont appliqués au projet, pas à chaque clé API.

> **Confidentialité :** sur le niveau gratuit, Google peut utiliser les requêtes et les réponses pour améliorer ses produits. N’envoyez pas de renseignements personnels d’étudiants, de secrets, de clés, de données confidentielles ni de contenu auquel vous n’avez pas le droit de transmettre à un fournisseur externe.

## 1. Obtenir une clé dans Google AI Studio

Pour les étapes détaillées de création et de dépannage, consultez le [guide étudiant : créer une clé API Google AI Studio](guides/creer-cle-api-google-ai-studio.md).

1. Ouvrez [Google AI Studio — clés API](https://aistudio.google.com/api-keys) et connectez-vous à un compte Google.
2. Sélectionnez **Create API key**. AI Studio peut créer un projet Google associé si nécessaire; suivez les indications affichées.
3. Copiez la clé et conservez-la dans un gestionnaire de secrets ou dans une variable d’environnement locale.
4. Dans les paramètres de la clé, limitez son usage à la **Gemini API** si cette option est offerte.

Ne placez jamais la clé dans le code Java, dans `application.yml`, dans le navigateur, dans une capture d’écran ou dans Git. Si une clé est publiée par erreur, révoquez-la dans AI Studio et créez-en une nouvelle.

## 2. Définir la clé dans le terminal

Spring AI peut lire la propriété `spring.ai.google.genai.api-key` depuis la variable d’environnement `SPRING_AI_GOOGLE_GENAI_API_KEY`.

**macOS ou Linux (zsh/bash) :**

```bash
export SPRING_AI_GOOGLE_GENAI_API_KEY="COLLER_LA_CLE_ICI"
```

**Windows PowerShell :**

```powershell
$env:SPRING_AI_GOOGLE_GENAI_API_KEY = "COLLER_LA_CLE_ICI"
```

**Windows Invite de commandes :**

```bat
set "SPRING_AI_GOOGLE_GENAI_API_KEY=COLLER_LA_CLE_ICI"
```

Ces commandes définissent la variable pour le terminal courant et les applications lancées depuis celui-ci. Évitez de l’ajouter à un fichier de configuration partagé ou au dépôt.

## 3. Configurer le modèle

Le projet d’exemple utilise **Java 21, Spring Boot 4.2.0 et Spring AI 2.1.0**. Il contient déjà le starter Google GenAI et une configuration Google Cloud/Vertex AI par défaut. La présence de la clé API sélectionne la Gemini Developer API d’AI Studio.

Le modèle par défaut du projet doit être confirmé avant chaque session. Pour cette configuration AI Studio, vous pouvez choisir un modèle actuel dans le tableau des modèles et des prix. Exemple de sélection à titre de configuration :

**macOS ou Linux :**

```bash
export GOOGLE_GENAI_MODEL="gemini-3.5-flash-lite"
```

**Windows PowerShell :**

```powershell
$env:GOOGLE_GENAI_MODEL = "gemini-3.5-flash-lite"
```

**Windows Invite de commandes :**

```bat
set "GOOGLE_GENAI_MODEL=gemini-3.5-flash-lite"
```

Vérifiez que le modèle choisi est disponible avec le niveau gratuit du projet et que le nom correspond à la version courante de l’API. Ne présumez pas qu’un ancien exemple utilisant Gemini 2.5 est encore sélectionnable.

### Dépendances Maven

Le projet fourni est basé sur Spring Boot 4.2.0, Spring AI 2.1.0 et Java 21. Voici les parties importantes du `pom.xml` :

```xml
<properties>
    <java.version>21</java.version>
    <spring-ai.version>2.1.0</spring-ai.version>
</properties>

<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>${spring-ai.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.ai</groupId>
        <artifactId>spring-ai-starter-model-google-genai</artifactId>
    </dependency>
</dependencies>
```

Le projet fourni inclut aussi les starters OpenAI et Validation. Consultez son [`pom.xml`](projet-chatbot-spring-ai/pom.xml) pour la version complète. Le BOM gère les versions cohérentes des composants Spring AI; ne donnez pas une version différente à chaque starter.

### Configuration `application.yml`

Exemple minimal pour appeler la Gemini Developer API :

```yaml
spring:
  ai:
    model:
      chat: google-genai
    google:
      genai:
        api-key: ${SPRING_AI_GOOGLE_GENAI_API_KEY}
        chat:
          model: ${GOOGLE_GENAI_MODEL:gemini-3.5-flash-lite}
          temperature: 0.4
```

La clé reste dans la variable d’environnement; ne l’inscrivez pas directement dans le YAML. Le [`application.yml`](projet-chatbot-spring-ai/src/main/resources/application.yml) du projet fourni ajoute la configuration Vertex AI et permet de choisir le fournisseur. Quand vous lancez le projet, la variable d’environnement `SPRING_AI_GOOGLE_GENAI_API_KEY` est prioritaire et fait utiliser la Gemini Developer API. Le nom du modèle peut être remplacé avec `GOOGLE_GENAI_MODEL` comme indiqué plus haut.

## 4. Lancer le chatbot du cours

Dans un terminal, placez-vous dans le projet :

```bash
cd projet-chatbot-spring-ai
mvn spring-boot:run
```

Ouvrez [http://localhost:8080](http://localhost:8080) pour utiliser l’interface Web. Chaque question fait un appel indépendant au modèle : cette première version n’a pas de mémoire conversationnelle.

On peut aussi appeler l’API directement :

```bash
curl -X POST http://localhost:8080/api/chat \
  -H 'Content-Type: application/json' \
  -d '{"message":"Explique les API REST en deux phrases."}'
```

La réponse est renvoyée au format JSON. Une erreur d’authentification, de quota ou de disponibilité du modèle doit être diagnostiquée dans le terminal et dans le tableau de bord AI Studio.

## 5. Vérifier les quotas et l’usage

Les limites peuvent dépendre du modèle et du projet. Elles ne se résument pas à un nombre fixe de requêtes quotidiennes : Google peut appliquer des limites de requêtes par minute, de tokens par minute et de requêtes par jour. Consultez **AI Studio → Dashboard → Rate limits / Usage** avant un laboratoire et répartissez les essais si un projet partagé atteint son quota.

Pour limiter les appels en développement, utilisez de courtes requêtes, évitez les boucles agentiques sans limite et fixez un nombre maximal d’itérations. Le niveau gratuit est destiné à l’expérimentation; ne supposez pas qu’il convient à une application publique ou à un usage de production.

## Références officielles

- [Google AI Studio — clés API](https://aistudio.google.com/api-keys)
- [Gemini API — démarrage](https://ai.google.dev/gemini-api/docs/get-started)
- [Gemini API — modèles et tarification](https://ai.google.dev/gemini-api/docs/pricing)
- [Gemini API — limites de débit](https://ai.google.dev/gemini-api/docs/rate-limits)
- [Spring AI — Google GenAI Chat](https://docs.spring.io/spring-ai/reference/api/chat/google-genai-chat.html)

Les noms des modèles, les accès gratuits et les quotas peuvent évoluer. Revérifiez ces pages avant le début de la session.
