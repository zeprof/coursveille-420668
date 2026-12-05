# Glossaire de l’IA générative et du développement agentique

**Version initiale — 4 décembre 2026**  
Glossaire évolutif pour le cours de développement agentique. Les noms anglais sont conservés parce qu’ils sont fréquents dans la documentation, les bibliothèques et les échanges entre développeurs.

> Les termes peuvent avoir des sens légèrement différents selon les fournisseurs et les frameworks. Lorsqu’un terme est propre à un outil, le glossaire le précise.

## 1. Modèles et génération de contenu

- **AI / IA (Artificial Intelligence / intelligence artificielle)** — Domaine qui regroupe des méthodes permettant à des systèmes d’accomplir des tâches associées à des capacités comme la perception, la prédiction, la génération ou la prise de décision.
- **Modèle (model)** — Système appris à partir de données et utilisé pour produire des prédictions, des représentations ou du contenu. Un modèle n’est pas à lui seul une application ou un agent.
- **LLM (Large Language Model)** — Modèle entraîné à traiter et générer du langage. Il produit généralement une suite de tokens à partir d’un contexte.
- **Modèle de fondation (foundation model)** — Modèle général entraîné sur de grandes quantités de données et réutilisable pour plusieurs tâches, souvent avec des instructions ou un ajustement supplémentaire.
- **Modèle de clavardage (chat model)** — Modèle conçu pour recevoir une conversation composée de messages et générer une réponse. Dans Spring AI, `ChatModel` est une abstraction Java pour ce type de modèle.
- **Modèle de décision (decision model)** — Modèle qui répond à des questions typées et bornées, par exemple oui/non, choix dans une liste ou score. L’API Spring AI `DecisionModel` représente ce type d’appel; ce n’est pas un moteur de règles déterministe.
- **System One** — Protocole de modèles de décision pris en charge par Spring AI, notamment pour le service Jev de TypeSafe et certaines implémentations locales ou autres fournisseurs. Le terme ne désigne pas une classe universelle de tous les modèles d’IA.
- **Jev** — Modèle de décision de TypeSafe qui renvoie des décisions structurées selon les questions et options fournies. Dans le cours, il peut illustrer un fournisseur de `DecisionModel`; l’API Spring AI et le modèle Jev sont deux choses distinctes.
- **Modèle d’embeddings (embedding model)** — Modèle qui transforme du contenu en vecteurs numériques représentant certains rapports de sens. Ces vecteurs servent notamment à rechercher des éléments similaires.
- **Modèle multimodal (multimodal model)** — Modèle qui accepte ou produit plusieurs types de contenu, par exemple texte, image, audio ou vidéo.
- **Inférence (inference)** — Utilisation d’un modèle déjà entraîné pour produire une réponse, une classification ou une autre sortie à partir d’une entrée.
- **Entraînement (training)** — Processus d’ajustement des paramètres d’un modèle à partir de données. L’appel d’un modèle dans une application est généralement de l’inférence, pas de l’entraînement.
- **Ajustement fin (fine-tuning)** — Entraînement supplémentaire d’un modèle préexistant sur des données ciblées. À distinguer de l’ajout de documents au contexte par RAG.
- **Génération (generation)** — Production de contenu par un modèle, par exemple une réponse, un résumé ou du code.
- **Hallucination (hallucination)** — Réponse générée qui semble plausible, mais contient une information fausse, inventée ou non appuyée. La fluidité d’une réponse ne prouve pas qu’elle est vraie.

## 2. Tokens, messages et paramètres

- **Token** — Unité de texte traitée par un modèle. Un token peut correspondre à un mot, à une partie de mot, à un signe ou à un autre fragment. Les tokens servent à mesurer le contexte et souvent le coût.
- **Tokenizer** — Composant qui découpe le texte en tokens selon le vocabulaire propre à un modèle.
- **Fenêtre de contexte (context window)** — Quantité maximale de tokens qu’un modèle peut traiter dans un appel. Le prompt, l’historique, les documents récupérés et les définitions d’outils peuvent tous en utiliser une partie.
- **Prompt** — Ensemble des messages, instructions, données et options transmis au modèle pour un appel.
- **Prompt système (system prompt / system message)** — Instructions de haut niveau fournies par l’application pour orienter le comportement du modèle. Ce n’est pas une frontière de sécurité suffisante à elle seule.
- **Message utilisateur (user message)** — Message contenant la demande ou les données fournies par la personne utilisatrice.
- **Message assistant (assistant message)** — Réponse précédente ou actuelle produite par le modèle dans une conversation.
- **Message outil (tool message / tool result)** — Résultat renvoyé par l’application après l’exécution d’un outil demandé par le modèle.
- **Gabarit de prompt (prompt template)** — Modèle de texte réutilisable contenant des champs qui seront remplis avec les données de l’appel.
- **Température (temperature)** — Paramètre qui influence la diversité de certaines générations. Une valeur plus basse réduit généralement la variation, sans rendre la sortie garantie ou déterministe.
- **Top-p** — Paramètre d’échantillonnage qui limite la sélection aux tokens couvrant une probabilité cumulative donnée. Son effet dépend du modèle et de la configuration.
- **Limite de sortie (max output tokens)** — Plafond du nombre de tokens que le modèle peut produire pour une réponse.
- **Réponse structurée (structured output)** — Sortie attendue dans une forme déterminée, par exemple JSON correspondant à un schéma. La validité du format ne garantit pas l’exactitude du contenu.
- **Schéma (schema / JSON Schema)** — Description des champs, types et contraintes attendus dans une donnée structurée.
- **Appel de modèle (model call / model invocation)** — Requête envoyée à un modèle et réponse obtenue, incluant éventuellement les options et métadonnées d’usage.

## 3. Façons de guider le modèle

- **Ingénierie de prompt (prompt engineering)** — Conception et amélioration des instructions, exemples, contexte et format d’une requête pour obtenir un comportement plus utile.
- **Zero-shot** — Demander une tâche sans fournir d’exemple de réponse dans le prompt.
- **One-shot** — Fournir un exemple dans le prompt pour illustrer la tâche attendue.
- **Few-shot** — Fournir quelques exemples dans le prompt afin d’illustrer la tâche ou le format souhaité.
- **Exemple (example)** — Paire d’entrée et de sortie ajoutée au prompt pour guider le modèle. Un exemple n’est pas une règle garantie.
- **Raisonnement en étapes (chain-of-thought prompting)** — Technique de prompt qui demande une résolution en plusieurs étapes. Les détails internes de raisonnement peuvent ne pas être exposés ni fiables; dans une application, on privilégie souvent une sortie vérifiable et un processus contrôlé.
- **Réflexion (reflection)** — Motif agentique où le système demande au modèle de relire, critiquer ou réviser une sortie précédente. Une autocritique peut aider à repérer certains défauts, mais ne garantit pas une correction et peut répéter les mêmes erreurs.
- **Auto-correction (self-correction)** — Tentative pour que le modèle corrige une sortie à partir d’une erreur, d’une validation ou d’une critique. Elle doit être encadrée par des critères et une limite de reprises.
- **Ancrage (grounding)** — Relier une réponse à des sources, des données ou des résultats d’outils disponibles dans le contexte de l’application.

## 4. RAG, documents et recherche

- **RAG (Retrieval-Augmented Generation / génération augmentée par récupération)** — Approche qui recherche des informations pertinentes dans une collection, puis ajoute ces informations au contexte d’un modèle avant la génération.
- **Ingestion (ingestion)** — Étapes de préparation des documents avant leur recherche : lecture, nettoyage, découpage, création des embeddings et indexation.
- **Chunk (segment)** — Portion d’un document utilisée comme unité de stockage et de recherche dans un système RAG. Un bon segment respecte autant que possible les limites sémantiques, comme les paragraphes ou les tableaux.
- **Chunking** — Découpage de documents en segments. Le choix de leur taille, de leur chevauchement et de leurs frontières influence la recherche et le contexte transmis au modèle.
- **Chevauchement (overlap)** — Portion de contenu répétée entre deux segments voisins pour réduire la perte de contexte aux frontières du découpage.
- **Embedding** — Vecteur numérique calculé pour représenter le contenu d’un texte ou d’un autre média dans un espace de comparaison.
- **Recherche vectorielle (vector search)** — Recherche d’éléments dont les vecteurs sont proches d’un vecteur de requête selon une mesure de similarité.
- **Base vectorielle / magasin de vecteurs (vector database / vector store)** — Système qui stocke des vecteurs, leurs contenus associés et parfois des métadonnées afin d’effectuer des recherches de similarité.
- **Récupération (retrieval)** — Recherche et sélection des documents ou segments susceptibles d’être utiles pour la question actuelle.
- **Top-k** — Nombre maximal de résultats retenus dans une recherche ou une sélection. Cette valeur est un paramètre, pas une mesure de qualité.
- **Reranking (reclassement)** — Réordonnancement d’une liste de résultats récupérés afin de placer les éléments les plus pertinents en premier.
- **Métadonnées (metadata)** — Informations associées à un document ou segment, comme son titre, sa date, sa source ou sa catégorie; elles peuvent servir à filtrer la recherche.
- **Citation / provenance (citation / provenance)** — Indication permettant de retrouver la source utilisée pour étayer une réponse. Une citation générée doit être vérifiée contre la source réelle.
- **Recherche sémantique (semantic search)** — Recherche par proximité de sens plutôt que par correspondance exacte des mots.

## 5. Outils et agents

- **Outil (tool)** — Fonction définie par l’application et mise à disposition du modèle, avec un nom, une description et des paramètres. L’application — pas le modèle — exécute le code de l’outil.
- **Appel d’outil (tool call)** — Demande structurée du modèle pour qu’un outil donné soit exécuté avec des arguments. La requête du modèle n’est pas encore l’exécution de l’action.
- **Function calling / tool calling** — Mécanisme par lequel le modèle choisit ou demande une fonction parmi celles présentées par l’application. L’application valide, exécute et renvoie le résultat.
- **Boucle agentique (agent loop)** — Cycle dans lequel le modèle reçoit un état, choisit une étape ou un outil, observe le résultat et continue jusqu’à une condition d’arrêt.
- **Agent** — Application qui utilise un modèle pour décider de certaines étapes d’une tâche, avec un ensemble de capacités, un état, des limites et des contrôles définis par le développeur.
- **IA agentique (agentic AI)** — Terme général pour des systèmes d’IA capables d’enchaîner des étapes ou d’utiliser des outils vers un objectif. Le terme n’a pas une définition unique et ne signifie pas que le système est pleinement autonome.
- **Harness / agent harness** — Code et mécanismes entourant le modèle pour gérer la boucle, les outils, la mémoire, les permissions, les limites et les vérifications de l’agent.
- **Workflow** — Processus dont les étapes sont principalement déterminées par le programme. Un workflow peut inclure un modèle sans être un agent autonome.
- **Orchestration** — Coordination des appels aux modèles, outils, agents, étapes de workflow et services externes.
- **Planification (planning)** — Choix ou organisation d’étapes pour atteindre un objectif. Selon le système, le plan peut être défini en code, généré par un modèle ou calculé par un planificateur.
- **ReAct (Reason + Act)** — Motif qui alterne raisonnement ou décision, action via un outil et observation du résultat. Les implémentations varient et doivent limiter les appels et contrôler les actions.
- **Réflexion dans une boucle d’agent** — Étape où l’agent évalue une progression ou une réponse précédente avant de poursuivre. À distinguer de la réflexion en Java, qui désigne l’inspection de classes et de méthodes à l’exécution.
- **Mémoire de conversation (chat memory)** — Historique conservé par l’application et réutilisé pour donner un contexte à des tours ultérieurs. Le modèle lui-même ne se souvient pas automatiquement des appels précédents.
- **Session** — Contexte persistant d’une interaction, généralement associé à un utilisateur ou à une tâche et contenant des messages ou des événements.
- **État (state)** — Données qui décrivent où en est une conversation, une tâche ou un workflow, et qui peuvent influencer la prochaine étape.
- **Supervision humaine / human-in-the-loop** — Intervention d’une personne pour approuver, corriger ou reprendre une étape, particulièrement lorsqu’une action a des conséquences importantes.
- **Multi-agent** — Architecture où plusieurs agents spécialisés collaborent ou sont coordonnés. Cela augmente les besoins de contrôle, d’observabilité et d’évaluation.
- **Agent superviseur (supervisor agent)** — Agent qui choisit ou coordonne des agents spécialisés selon leur description et la tâche.
- **Condition d’arrêt (stop condition)** — Critère qui termine une boucle ou une tâche, par exemple résultat obtenu, budget d’étapes atteint, délai dépassé ou approbation requise.

## 6. MCP et connexions entre systèmes

- **MCP (Model Context Protocol)** — Protocole ouvert qui normalise la façon dont une application d’IA se connecte à des capacités externes. MCP définit notamment les outils, ressources et prompts exposés par des serveurs.
- **Hôte MCP (MCP host)** — Application d’IA qui utilise MCP et gère une ou plusieurs connexions à des serveurs MCP.
- **Client MCP (MCP client)** — Partie de l’hôte qui communique avec un serveur MCP donné.
- **Serveur MCP (MCP server)** — Programme qui expose des capacités ou des données au moyen du protocole MCP. Le terme « serveur » décrit son rôle logique; il peut aussi être lancé localement.
- **Outil MCP (MCP tool)** — Action exécutable exposée par un serveur MCP, avec une description et des paramètres.
- **Ressource MCP (MCP resource)** — Donnée ou contenu exposé par un serveur MCP pour fournir du contexte, généralement sans représenter une action de modification.
- **Prompt MCP (MCP prompt)** — Modèle d’instructions réutilisable exposé par un serveur MCP.
- **Transport MCP (MCP transport)** — Moyen de transmettre les messages du protocole, par exemple `stdio` ou HTTP Streamable.
- **stdio** — Transport local qui communique avec le serveur MCP par l’entrée et la sortie standard d’un processus.
- **HTTP Streamable (Streamable HTTP)** — Transport HTTP permettant l’échange de messages MCP avec prise en charge du streaming.
- **A2A (Agent2Agent)** — Protocole visant la communication entre agents ou services agentiques. À distinguer de MCP, qui sert principalement à connecter une application à des outils et à des sources de contexte.

## 7. Évaluation, qualité et observation

- **Eval / évaluation (evaluation)** — Mesure structurée du comportement d’un modèle ou d’une application d’IA à partir de critères et de cas définis. Le terme *evals* désigne souvent une suite répétable de ces évaluations.
- **Jeu d’évaluation (eval dataset / test set)** — Ensemble d’entrées et parfois de réponses de référence utilisé pour évaluer un système.
- **Cas de référence (golden case)** — Exemple représentatif avec une entrée et un résultat attendu ou des critères précis, conservé pour comparer des changements.
- **Évaluateur (evaluator / judge)** — Règle, programme ou modèle qui attribue un résultat selon un critère. Un évaluateur basé sur un LLM peut lui-même être erroné et doit être vérifié.
- **Métrique (metric)** — Mesure calculée pour comparer un résultat, par exemple exactitude, pertinence, taux de réussite d’un outil, coût ou latence.
- **Régression (regression)** — Dégradation d’un comportement auparavant satisfaisant après un changement de modèle, de prompt, de données ou de code.
- **Robustesse (robustness)** — Capacité d’un système à conserver un comportement acceptable sur des variations et des cas difficiles, pas seulement sur des exemples idéaux.
- **Observabilité (observability)** — Capacité à comprendre le fonctionnement d’un système à partir de ses journaux, mesures et traces.
- **Trace (trace)** — Enregistrement d’un parcours complet d’exécution, incluant par exemple les appels au modèle, les outils et les durées.
- **Latence (latency)** — Temps écoulé entre une requête et la réponse, ou entre deux étapes d’un système.
- **Débit (throughput)** — Nombre de requêtes ou d’opérations qu’un système traite pendant une période donnée.
- **Jetons d’entrée / de sortie (input / output tokens)** — Tokens consommés par le prompt et tokens produits par la réponse; utilisés pour comprendre l’usage et parfois le coût.
- **Reprise (retry)** — Nouvelle tentative après un échec temporaire. Les reprises doivent être limitées et distinguer les erreurs récupérables des erreurs permanentes.
- **Repli (fallback)** — Chemin alternatif utilisé lorsqu’un fournisseur, modèle ou outil ne répond pas ou ne peut pas accomplir la tâche.

## 8. Sécurité et contrôle

- **Injection de prompt (prompt injection)** — Instructions malveillantes ou non fiables présentes dans une requête ou des données consultées, qui tentent de détourner le comportement du modèle.
- **Données non fiables (untrusted input)** — Contenu provenant d’un utilisateur, d’un document, d’un site ou d’un outil et qui ne doit pas être traité automatiquement comme une instruction légitime.
- **Garde-fou (guardrail)** — Contrôle qui vérifie ou limite les entrées, les sorties ou les actions d’un système d’IA. Un garde-fou réduit certains risques, sans assurer une protection absolue.
- **Permission minimale (least privilege)** — Principe qui donne à un agent ou à un outil uniquement les droits nécessaires à sa tâche.
- **Confirmation d’action (tool approval / human approval)** — Étape où l’application attend qu’une personne autorise un appel d’outil avant son exécution.
- **Sandbox / bac à sable** — Environnement isolé qui limite ce qu’un programme peut lire, modifier ou contacter. Une sandbox réduit l’impact de certains comportements ou bogues; elle ne rend pas toutes les actions sans risque.
- **Sandboxing / isolation d’exécution** — Pratique consistant à exécuter du code ou un agent dans un environnement séparé avec des limites explicites sur les fichiers, le réseau, les processus, les ressources et les secrets.
- **Docker Sandboxes (`sbx`)** — Outil Docker pour lancer des agents de programmation dans des environnements isolés, notamment des microVM. `sbx` sandboxe le processus de l’agent et son environnement; si l’agent appelle un LLM distant, le modèle continue de s’exécuter chez le fournisseur. Les répertoires partagés, les règles réseau et les identifiants transférés restent des limites à examiner.
- **MicroVM (micro-machine virtuelle)** — Machine virtuelle légère avec son propre noyau, utilisée pour isoler des processus. Docker Sandboxes utilise des microVM pour isoler les agents de programmation des processus et fichiers hôtes, selon les ressources explicitement partagées.
- **Isolation réseau (network isolation)** — Limitation des connexions qu’un environnement isolé peut établir. Une sandbox qui a accès à Internet ou à des services hôtes peut toujours agir sur ces destinations autorisées.
- **Espace de travail partagé (shared workspace)** — Répertoire de l’hôte rendu accessible à la sandbox. En mode lecture-écriture, les modifications de l’agent affectent les fichiers partagés même si son processus est isolé.
- **Secret** — Information d’authentification, comme une clé API ou un jeton. Un secret doit être stocké hors du code source, des dépôts et des journaux accessibles.
- **Clé API (API key)** — Identifiant utilisé par un programme pour accéder à une API. Elle doit rester côté serveur et être protégée; ne pas l’exposer dans un navigateur ou un dépôt Git.
- **Authentification** — Vérification de l’identité d’un utilisateur, d’un service ou d’un client.
- **Autorisation** — Vérification des actions ou ressources auxquelles une identité authentifiée a le droit d’accéder.
- **Données sensibles** — Informations qui ne devraient pas être transmises à un modèle ou fournisseur sans justification, autorisation et contrôles adaptés.

## 9. Termes de développement utilisés dans le cours

- **Spring Boot** — Framework Java qui aide à créer et configurer des applications Spring, notamment des API Web.
- **Spring AI** — Projet Spring qui fournit des abstractions et intégrations Java pour les modèles, les outils, le RAG, MCP et d’autres capacités d’IA.
- **`ChatClient`** — API fluide de Spring AI pour construire et envoyer des requêtes de clavardage à un modèle.
- **Advisor (Spring AI)** — Composant Spring AI qui intervient autour d’un appel de modèle pour ajouter un comportement comme la mémoire, le RAG, l’appel d’outils ou des vérifications.
- **Starter (Spring Boot)** — Dépendance qui regroupe les éléments nécessaires à une intégration et simplifie sa configuration automatique.
- **Maven** — Outil de construction et de gestion des dépendances fréquemment utilisé pour les projets Java.
- **BOM (Bill of Materials)** — Fichier de gestion qui aligne les versions d’un groupe de dépendances afin qu’elles restent compatibles.
- **Variable d’environnement (environment variable)** — Valeur fournie au processus par son environnement, souvent utilisée pour configurer un service ou transmettre un secret sans l’écrire dans le code.
- **Endpoint** — Adresse ou route à laquelle une application ou un service reçoit des requêtes.
- **API REST** — Interface Web qui expose des opérations via des routes HTTP et des conventions de représentation des données.
- **Embabel** — Framework JVM pour créer des flux agentiques à partir d’actions, de buts et de modèles de domaine; il s’intègre à l’écosystème Spring et peut être utilisé depuis Java ou Kotlin.
- **LangChain4j** — Bibliothèque Java/JVM qui fournit des intégrations de modèles et des abstractions pour outils, mémoire, RAG et agents.
- **Google AI Studio** — Interface de Google pour expérimenter avec Gemini et obtenir des clés de la Gemini Developer API.
- **Gemini Developer API** — API Google qui donne accès aux modèles Gemini avec une clé API, par exemple depuis AI Studio.
- **Vertex AI** — Plateforme Google Cloud pour accéder à des modèles et services d’IA avec un projet Cloud, des identifiants et des contrôles Google Cloud.
- **ADC (Application Default Credentials)** — Mécanisme Google pour qu’une application trouve les identifiants disponibles dans son environnement, notamment pour Vertex AI.
- **`AGENTS.md`** — Fichier de consignes de dépôt reconnu par certains assistants de programmation. Il peut décrire les conventions et commandes d’un projet; son effet dépend de l’outil utilisé et il ne remplace ni les tests ni la revue du code.
- **Skill** — Paquet réutilisable d’instructions, de ressources ou de procédures destiné à guider un assistant ou un agent. Le format et le mode de découverte dépendent de l’écosystème; un skill n’est pas automatiquement un outil MCP.

## 10. Distinctions à retenir

- **LLM ≠ agent** : le LLM est un modèle; l’agent est une application qui l’entoure de capacités, d’état, de boucles et de contrôles.
- **Appel d’outil ≠ exécution** : le modèle peut demander un outil; c’est le programme qui valide et exécute le code.
- **MCP ≠ agent** : MCP est un protocole de connexion; il ne définit pas à lui seul la logique de l’agent.
- **Skill ≠ outil** : un skill guide le comportement; un outil exécute une fonction.
- **RAG ≠ fine-tuning** : RAG ajoute des passages récupérés au contexte; le fine-tuning ajuste les paramètres du modèle.
- **Sortie structurée ≠ vérité** : un JSON conforme à un schéma peut contenir des valeurs incorrectes.
- **Mémoire applicative ≠ mémoire du modèle** : l’application conserve et renvoie du contexte; un modèle de clavardage standard ne se souvient pas automatiquement des appels précédents.
- **Confiance ≠ exactitude** : un score ou une probabilité doit être évalué et ne suffit pas à autoriser seul une action risquée.
- **Agentique ≠ autonome sans limites** : les outils, permissions, budgets, conditions d’arrêt et validations humaines sont définis par le système logiciel.

## Références pour approfondir

- [Concepts de l’IA — Spring AI](https://docs.spring.io/spring-ai/reference/2.1-SNAPSHOT/concepts.html)
- [Appels d’outils — Spring AI](https://docs.spring.io/spring-ai/reference/api/tools.html)
- [Decision Models — Spring AI](https://docs.spring.io/spring-ai/reference/api/decision.html)
- [Introduction — Model Context Protocol](https://modelcontextprotocol.io/docs/getting-started/intro)
- [Agents et IA agentique — LangChain4j](https://docs.langchain4j.dev/tutorials/agents/)
- [Framework Embabel](https://github.com/embabel/embabel-agent)
- [Docker Sandboxes — modèle de sécurité](https://docs.docker.com/ai/sandboxes/security/)
- [`sbx` — référence CLI Docker](https://docs.docker.com/reference/cli/sbx/)
- [Gemini API — démarrage](https://ai.google.dev/gemini-api/docs/get-started)

Ce glossaire est un document de cours vivant. Ajouter de nouveaux termes au fil des séances, et préciser les différences de vocabulaire lorsqu’un framework emploie un terme d’une manière particulière.
