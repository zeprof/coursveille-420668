# Programme du cours — IA agentique

**Durée :** 90 heures · **Format :** 15 séances de 6 heures  
**Fil conducteur :** construire progressivement une application d’IA, puis lui ajouter des capacités agentiques contrôlées.

Chaque séance combine des notions, une démonstration et un atelier. Les durées détaillées peuvent être adaptées au rythme du groupe et aux pauses.

Le [glossaire du cours](glossaire.md) définit les principaux termes et sera enrichi au fil des séances.

| Séance | Matière principale | Atelier / résultat attendu |
|---|---|---|
| 1 | IA générative, LLM, tokens, contexte, prompt, hallucinations; modèle, application d’IA et agent | Lancer le chatbot Spring Boot / Spring AI et suivre une requête simple jusqu’au modèle |
| 2 | Prompts, messages, paramètres, réponses libres et structurées, validation; première introduction aux *evals* par exemples | Créer un petit jeu de cas entrée/résultat attendu, puis comparer deux prompts et valider la sortie structurée |
| 3 | Spring AI et `ChatClient`; Google Cloud et Vertex AI : projet, activation des API, IAM, région, quotas et identifiants ADC; distinction avec la Gemini Developer API; `DecisionModel` : réponses oui/non, choix et score avec probabilités | Configurer un appel Gemini via Vertex AI; si l’accès Google Cloud n’est pas prêt, utiliser la Gemini Developer API ou un fournisseur de repli. Puis classer des messages étudiants, évaluer les décisions sur le jeu de cas de la séance 2 et définir un seuil avec révision humaine lorsque la confiance est insuffisante |
| 4 | Outils et *function calling* : le modèle propose l’appel, l’application exécute la fonction; premières frontières de sécurité, principe du sandboxing et cas d’évaluation d’outils | Ajouter un outil de calcul, de catalogue ou d’horaire; repérer les accès nécessaires, examiner les cas où l’outil ne devrait pas être appelé et discuter de l’endroit où son code s’exécute |
| 5 | Agent, workflow, orchestration, état, boucle, planification et conditions d’arrêt | Comparer un workflow déterministe à une boucle agentique limitée |
| 6 | *Skills* : consignes et procédures réutilisables; différence entre skill, outil et protocole | Écrire un skill pour une tâche pédagogique récurrente et observer son effet |
| 7 | MCP : hôte, client, serveur; outils, ressources et prompts | Connecter l’application à un serveur MCP existant |
| 8 | Conception et création d’un serveur MCP; contrats et permissions | Exposer des données ou fonctions d’un domaine familier au moyen d’un serveur MCP |
| 9 | Historique, mémoire conversationnelle, état de tâche et persistance | Ajouter une mémoire conversationnelle et distinguer ce qui est conservé de ce qui est fourni au modèle |
| 10 | Embeddings, recherche sémantique, récupération augmentée par génération (RAG) et citations; lancement du projet intégrateur | Construire un assistant documentaire, puis choisir le problème du projet, définir son MVP, son architecture et ses premiers critères de réussite |
| 11 | Sécurité : données sensibles, injection de prompt, permissions, validation, confirmation humaine et isolation d’exécution | Présenter une première tranche fonctionnelle du projet et son modèle de menaces; restreindre les outils et les actions; démonstration de Docker Sandboxes (`sbx`) et de ses limites |
| 12 | Gestion des erreurs, délais, reprises, coûts, latence et observabilité | Ajouter des traces et des mécanismes de repli; faire une démonstration intermédiaire du projet |
| 13 | **Evals (évaluation des systèmes d’IA)** : jeux de données, critères, évaluateurs, robustesse, non-déterminisme et régression | Construire et exécuter une suite d’evals sur le projet; analyser les échecs et comparer deux versions ou configurations |
| 14 | Frameworks Java : comparaison Spring AI, LangChain4j et introduction facultative à Embabel (actions, buts, planification) | Stabiliser le projet, revoir son architecture et, si pertinent, comparer une abstraction de framework sans imposer une réécriture |
| 15 | Démonstrations du projet intégrateur, revue et retour critique | Présenter l’agent, son architecture, les résultats de ses evals, ses limites et ses choix de sécurité |

## Place des evals dans le parcours

Les evals sont introduites dès la séance 2 et réutilisées lorsque les étudiants ajoutent une nouvelle capacité : décisions typées, outils, mémoire et RAG. La séance 13 est le bloc principal consacré à leur conception et à leur exécution systématiques; le projet final doit présenter les résultats obtenus.

Les étudiants apprendront à constituer des cas représentatifs avec entrées et résultats attendus, choisir des critères adaptés à la tâche, analyser les erreurs et comparer les changements de prompt, de modèle ou de code. Ils distingueront les tests unitaires déterministes du code classique des evals qui mesurent un comportement probabiliste. Les evals réduisent les angles morts, mais ne prouvent pas qu’un agent est correct dans tous les cas.

## Progression du sandboxing

Introduire le sandboxing dès la séance 4, au moment où l’application commence à exécuter des outils : les étudiants doivent identifier où s’exécute chaque action et quels fichiers, services, secrets et destinations réseau sont accessibles. Reprendre ces limites en profondeur à la séance 11, avec une démonstration de Docker Sandboxes (`sbx`) si les postes et les systèmes d’exploitation du laboratoire le permettent.

Préciser que `sbx` isole surtout des agents de programmation dans une microVM; ce n’est pas un mécanisme qui enferme à lui seul un modèle Gemini distant ou les appels d’outils de toute application Spring AI. Examiner les ressources partagées et les limites réseau avant de considérer un agent comme isolé.

## Pourquoi placer `DecisionModel` en séance 3 ?

La séance 2 présente déjà les sorties structurées. En séance 3, les étudiants peuvent comparer une réponse générée en texte ou selon un schéma avec une décision typée dont les réponses possibles sont définies à l’avance. Cette étape prépare naturellement l’ajout d’outils en séance 4 : l’application peut utiliser une décision pour classer ou router une demande avant qu’un agent n’exécute une action.

La configuration de Vertex AI s’insère dans la même séance, au moment de brancher l’application Spring AI à Gemini. Présenter seulement les notions nécessaires pour exécuter et sécuriser un appel : projet Google Cloud, API activée, accès IAM, région prise en charge, quotas et ADC. Comparer brièvement ce mode avec la Gemini Developer API d’AI Studio, qui utilise une clé API. Vérifier à l’avance les crédits, l’accès aux modèles et les régions du projet de cours; prévoir la Developer API ou Ollama comme solution de repli si Vertex AI n’est pas prêt.

Prévoir environ **45 à 60 minutes** pour les concepts et la configuration Vertex AI, puis **60 à 90 minutes** pour la notion et l’atelier `DecisionModel`. Utiliser, par exemple, les catégories `horaire`, `inscription`, `contenu du cours` et `autre`, puis demander au code de router automatiquement les réponses au-dessus d’un seuil choisi. Les autres cas sont envoyés en révision humaine. Souligner qu’une probabilité n’est pas une garantie de justesse et que le modèle de décision n’est pas un moteur de règles.

Jev peut être présenté comme un fournisseur / modèle de décision compatible avec le protocole System One. Il demeure facultatif : l’objectif obligatoire est de comprendre l’interface `DecisionModel`, les décisions typées, l’usage prudent de la confiance et les mécanismes de repli.

## Projet intégrateur suggéré

Un assistant de soutien aux étudiants peut répondre à partir du plan de cours, classer les demandes avec `DecisionModel`, consulter un horaire par outil ou MCP, puis demander confirmation avant toute modification. Les équipes documentent les permissions, les cas d’évaluation et les limites connues de leur solution.

Le projet commence à la séance 10 et dispose de **cinq semaines de développement guidé, des séances 11 à 15**. La séance 10 sert au lancement : équipes, problème, public cible, MVP, architecture et critères de réussite. Pendant les séances 11 à 14, réserver environ **90 à 120 minutes de studio d’équipe par bloc de six heures**, en plus du travail entre les séances. La séance 15 est consacrée aux démonstrations et à la revue.

Jalons proposés :

1. **Séance 10 — cadrage :** problème et utilisateurs, limites du MVP, architecture, fournisseur de modèle et critères de réussite.
2. **Séance 11 — première tranche :** un parcours de bout en bout fonctionnel, avec les permissions et confirmations nécessaires.
3. **Séance 12 — fiabilité :** gestion des erreurs, traces, coûts et démonstration intermédiaire.
4. **Séance 13 — Evals :** jeu de cas, résultats de référence, analyse des échecs et corrections prioritaires.
5. **Séance 14 — stabilisation :** régression, revue de sécurité, documentation et préparation de la démonstration.
6. **Séance 15 — présentation :** démonstration, résultats d’évaluation, limites et leçons apprises.

## Références pour la séance 3

- [Spring AI — Google GenAI Chat et configuration Vertex AI](https://docs.spring.io/spring-ai/reference/api/chat/google-genai-chat.html)
- [Google Cloud — Application Default Credentials](https://cloud.google.com/docs/authentication/application-default-credentials)
- [Google Cloud — Gemini et AI Studio](https://cloud.google.com/ai/gemini)
