# Créer une clé API Google AI Studio

Ce guide explique comment créer une clé pour appeler la **Gemini Developer API** depuis les exercices du cours, puis la transmettre au projet Spring AI sans l’inscrire dans le code.

> Une clé API est un secret. Une personne qui la récupère peut utiliser les quotas associés au projet et, selon la configuration, entraîner des frais. Ne la montrez pas à l’écran et ne la partagez pas dans un dépôt, un devoir public, une capture d’écran ou un message.

## 1. Ouvrir AI Studio

1. Ouvrez [Google AI Studio — API keys](https://aistudio.google.com/api-keys).
2. Connectez-vous au compte Google que vous utiliserez pour le cours.
3. Si les conditions d’utilisation s’affichent, lisez-les et acceptez-les seulement si vous êtes autorisé à le faire.

Un compte sans projet peut se voir proposer un projet par défaut. Si vous avez déjà un projet Google Cloud, il pourrait être nécessaire de l’importer dans AI Studio avant de pouvoir y créer une clé. Une organisation scolaire peut aussi empêcher la création de projets ou de clés; dans ce cas, communiquez avec l’enseignant ou l’administrateur Google Cloud.

## 2. Créer la clé

1. Dans la page **API keys**, sélectionnez **Create API key**.
2. Dans la fenêtre de création, choisissez un projet existant accessible ou créez le projet proposé, si l’option est disponible.
3. Donnez à la clé un nom qui vous aidera à la reconnaître, par exemple `cours-420668-labo-1`, si AI Studio propose cette option.
4. Créez la clé et copiez-la dans un gestionnaire de mots de passe ou dans un emplacement temporaire privé.
5. Vérifiez que la clé est limitée à la **Gemini API**. Les clés créées directement dans AI Studio sont configurées pour Gemini; pour une ancienne clé marquée **Unrestricted**, suivez l’option **Add restrictions** et choisissez **Restrict to Gemini API only**.

La clé est associée à un projet Google Cloud. Les quotas s’appliquent au projet et peuvent être partagés par plusieurs clés. Consultez les limites affichées dans AI Studio avant un laboratoire.

### Type de clé et première activation

AI Studio crée maintenant les nouvelles clés comme des **clés d’autorisation** (*authorization keys* ou *auth keys*), liées à un compte de service et limitées à la Gemini API. Les anciennes clés **standard** sans restriction ne sont plus acceptées par la Gemini API; une clé standard explicitement restreinte à Gemini peut continuer de fonctionner. Le type de clé est indiqué dans la colonne **Key Type** d’AI Studio.

Une nouvelle clé d’autorisation peut prendre jusqu’à une minute avant d’être active. Si le premier appel répond `401 UNAUTHENTICATED`, attendez environ une minute et réessayez avant de modifier la configuration.

## 3. Fournir la clé au projet du cours

Le projet `projet-chatbot-spring-ai` lit la clé dans la variable d’environnement `SPRING_AI_GOOGLE_GENAI_API_KEY`. Définissez-la dans le terminal où vous lancerez l’application.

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

Remplacez `COLLER_LA_CLE_ICI` par votre clé, sans conserver les guillemets du texte de remplacement. Ces commandes gardent la variable dans le terminal courant; ouvrez un nouveau terminal pour repartir sans cette variable. Ne copiez pas la clé dans `application.yml`, le code Java ou le code du navigateur.

Ensuite, lancez le projet comme indiqué dans le [guide de démarrage Spring AI](../GettingStartedAIStudio.md).

## 4. Distinguer la clé AI Studio de Vertex AI

Cette clé sert à la **Gemini Developer API** appelée depuis Google AI Studio. Elle n’est pas la méthode d’authentification habituelle de **Vertex AI**. Dans les exercices Vertex AI, l’application utilise un projet Google Cloud, une région, des permissions IAM et des identifiants **Application Default Credentials (ADC)**. Consultez le README du projet pour choisir le fournisseur et sa configuration.

## 5. Protéger la clé

- Ne commitez jamais la clé dans Git. Le dépôt contient le code et les fichiers de configuration, pas les secrets personnels.
- Ne placez jamais une clé dans une page Web ou une application cliente distribuée aux utilisateurs. Un secret présent dans le navigateur peut être récupéré.
- N’envoyez pas de renseignements personnels d’étudiants, de mots de passe ou de données confidentielles dans les requêtes du niveau gratuit.
- Vérifiez les quotas et les conditions d’utilisation dans AI Studio; ils peuvent changer et s’appliquent au projet.
- Si la clé a été partagée ou publiée, désactivez-la ou supprimez-la dans AI Studio, créez-en une nouvelle et remplacez la variable d’environnement.

## Dépannage

| Problème | Vérification ou solution |
| --- | --- |
| Le bouton **Create API key** est absent ou désactivé | Vérifiez le compte connecté et les permissions du projet. Un administrateur peut devoir autoriser la création de projets ou de clés. |
| Aucun projet n’apparaît | Importez le projet Google Cloud depuis **Dashboard → Projects → Import projects**, si vous avez les droits nécessaires. |
| Spring AI signale une erreur d’authentification | Vérifiez le nom exact `SPRING_AI_GOOGLE_GENAI_API_KEY`, puis relancez l’application depuis le terminal où la variable a été définie. Ne partagez jamais la valeur de la clé dans une capture ou un rapport. |
| Une nouvelle clé renvoie immédiatement `401 UNAUTHENTICATED` | Une clé d’autorisation peut demander jusqu’à une minute pour s’activer. Attendez environ une minute et réessayez. |
| La clé est marquée **Unrestricted** | Une ancienne clé standard sans restriction sera rejetée. Créez une nouvelle clé dans AI Studio ou restreignez l’ancienne clé à la Gemini API si l’interface vous le permet. |
| Une clé AI Studio ne fonctionne toujours pas avec l’exemple Spring | Vérifiez d’abord la variable d’environnement et la version du modèle. Le projet du cours utilise Spring AI 2.1.0 : validez le démarrage avec une clé créée récemment avant le laboratoire, car la documentation Spring AI décrit l’authentification par clé API sans nommer séparément les nouveaux types de clés Google. |

## Références

- [Google AI Studio — clés API](https://aistudio.google.com/api-keys)
- [Google — utiliser et sécuriser les clés Gemini API](https://ai.google.dev/gemini-api/docs/api-key)
- [Guide de démarrage AI Studio et Spring AI](../GettingStartedAIStudio.md)
- [Projet chatbot Spring AI](../projet-chatbot-spring-ai/README.md)
