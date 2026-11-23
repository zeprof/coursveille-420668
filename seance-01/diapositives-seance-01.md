---
marp: true
theme: default
paginate: true
title: Séance 1 — Découvrir l’IA générative et les agents
---

# Découvrir l’IA générative et les agents

**Séance 1 · Développement d’applications agentiques**  
Cours de 90 heures · bloc de 6 heures

<!-- Notes: Présenter le cours comme un cours de développement logiciel augmenté par des modèles, et non comme un cours où l’on apprend seulement à écrire des prompts. -->

---

## Objectifs de la séance

À la fin de la séance, vous pourrez :

- expliquer ce qu’un LLM fait lorsqu’il produit une réponse;
- distinguer un modèle, une application d’IA et un agent;
- décrire le trajet d’une requête entre un client, Spring Boot et un LLM;
- envoyer une première requête au modèle depuis un chatbot;
- nommer quelques limites à prévoir dans une application réelle.

---

## Le parcours du cours

**Modèle → application → outils → agent → intégrations → projet**

Nous commencerons par une application qui pose une question à un modèle. Ensuite, nous ajouterons des sorties structurées, des outils, de la mémoire, du RAG et des connexions MCP. Nous apprendrons aussi à limiter et à évaluer ces systèmes.

**Question de départ :** qu’est-ce qui change quand un programme peut choisir une action?

---

## Intelligence artificielle générative

Un modèle génératif produit une suite de contenus à partir d’une entrée : texte, code, image, audio ou autres données selon le modèle.

Un LLM (*Large Language Model*) génère du texte en estimant les prochains éléments probables à partir du contexte fourni.

Il ne consulte pas automatiquement Internet, vos fichiers ou vos bases de données. L’application doit lui fournir ces informations ou lui donner accès à des outils.

---

## Modèle de langage : vocabulaire de base

- **Token** : unité de texte traitée par le modèle; ce n’est pas toujours un mot.
- **Contexte** : instructions et données visibles par le modèle pour un appel.
- **Fenêtre de contexte** : quantité maximale de contenu utilisable dans un appel.
- **Prompt** : messages et données transmis au modèle.
- **Réponse** : contenu généré, parfois accompagné de métadonnées ou d’appels d’outils.

La taille du contexte, la qualité de la réponse, le coût et le temps de réponse dépendent du modèle et de la requête.

---

## Prédiction ne veut pas dire vérification

Un LLM peut produire une réponse fluide qui contient une erreur. Il peut aussi manquer d’information, interpréter la demande de travers ou inventer un détail plausible.

Pour une application, il faut donc réfléchir à :

- quelles données le modèle reçoit;
- quel format l’application attend;
- comment vérifier ou refuser une réponse;
- quelles actions exigent l’approbation d’une personne.

---

## Modèle, application et agent

| Élément | Rôle |
|---|---|
| **Modèle** | Génère une réponse ou propose un appel d’outil |
| **Application d’IA** | Prépare les messages, appelle le modèle et traite sa réponse |
| **Agent** | Application qui orchestre des étapes, des outils et un état pour atteindre un but |

Le modèle seul n’est pas l’application. L’agent est le système logiciel qui l’entoure.

---

## Anatomie d’un appel au LLM

```text
Utilisateur
    │ question
    ▼
API Spring Boot
    │ instructions + question
    ▼
Spring AI ───────► Fournisseur de modèle
    │ réponse ◄───────┘
    ▼
API Spring Boot
    │ réponse
    ▼
Utilisateur
```

Spring AI fournit des abstractions Java pour brancher un modèle à une application Spring. L’appel réseau et l’authentification restent des éléments à configurer.

---

## Une première requête

```java
String answer = chatClient.prompt()
    .user("Explique les API REST en deux phrases.")
    .call()
    .content();
```

L’application contrôle le moment de l’appel et le texte envoyé. Le modèle produit le contenu de la réponse.

**À observer :** entrée, sortie, délai, erreurs et nombre de requêtes.

---

## Prompt : donner un cadre utile

Un prompt peut inclure :

- une **instruction système** qui définit le rôle ou les règles;
- un **message utilisateur** qui porte la demande;
- du **contexte** provenant de l’application;
- des exemples ou un format de sortie attendu.

Un prompt peut orienter le modèle, mais il ne remplace pas les contrôles dans le code.

---

## Réponses en texte ou données structurées

Le texte libre est pratique pour une conversation. Une application a souvent besoin d’un résultat plus prévisible, par exemple :

```json
{
  "categorie": "inscription",
  "urgence": "normale",
  "resume": "Question sur le choix de cours"
}
```

Le code doit valider le résultat avant de l’utiliser. Un JSON valide n’est pas nécessairement une réponse correcte.

---

## Outils : le modèle propose, le programme exécute

Un outil est une fonction que l’application rend disponible : chercher un cours, calculer un total ou consulter un horaire.

```text
Question → le modèle choisit un outil → l’application exécute le code
         → résultat de l’outil → réponse formulée par le modèle
```

Le modèle ne devrait recevoir que les outils nécessaires. L’application garde la responsabilité des permissions et des actions effectuées.

---

## Agent et workflow

- Un **workflow** suit des étapes décidées à l’avance par le développeur.
- Un **agent** peut choisir parmi des étapes ou des outils autorisés, selon l’état et le but.
- Un système peut combiner les deux : décisions flexibles à l’intérieur de limites codées.

Un agent utile possède des conditions d’arrêt, des limites de temps et un plan de repli en cas d’échec.

---

## Skills et MCP

**Skill** : ensemble réutilisable d’instructions ou de procédures qui aide un agent à accomplir un type de tâche. Le sens précis dépend de la plateforme.

**MCP** (*Model Context Protocol*) : protocole qui standardise la connexion entre une application d’IA et des serveurs qui exposent des outils, des ressources ou des prompts.

Un skill guide le comportement; MCP définit une façon de connecter des capacités. Ils ne sont pas interchangeables.

---

## Limites et responsabilité

Avant d’ajouter de l’autonomie, demandez-vous :

1. Quelles données sont envoyées au fournisseur?
2. Quelles actions l’application permet-elle?
3. Qu’est-ce qui doit être validé ou confirmé par une personne?
4. Comment reconnaît-on une réponse incorrecte ou un appel d’outil inapproprié?

Ne placez jamais une clé API dans le navigateur, le dépôt Git ou une capture d’écran.

---

## Atelier : premier chatbot

Dans le projet fourni :

1. démarrer l’application Spring Boot;
2. poser une question depuis la page Web;
3. suivre la requête jusqu’au service Spring AI;
4. changer l’instruction système;
5. comparer deux formulations de la même question;
6. observer une erreur de configuration et la diagnostiquer.

Le chatbot n’a pas encore de mémoire, d’outils ni d’accès aux documents.

---

## Horaire suggéré pour les 6 heures

| Temps | Activité |
|---|---|
| 0:00–0:30 | Accueil, attentes et sondage sur l’IA |
| 0:30–1:30 | LLM, tokens, contexte et limites |
| 1:30–1:40 | Pause |
| 1:40–2:30 | Modèle, application, agent et premier appel |
| 2:30–3:00 | Dîner / pause |
| 3:00–4:45 | Atelier chatbot Spring AI |
| 4:45–4:55 | Pause |
| 4:55–5:35 | Outils, skills, MCP et sécurité : aperçu |
| 5:35–6:00 | Retour, questions et billet de sortie |

---

## Billet de sortie

Avant de quitter, répondez en quelques lignes :

- Quelle est la différence entre un LLM et un agent?
- Quel élément de l’application contrôle les permissions d’un outil?
- Quelle limite du chatbot avez-vous observée aujourd’hui?
- Quelle capacité aimeriez-vous lui ajouter ensuite?

**Prochaine étape :** faire produire au modèle une réponse structurée que le code peut valider.

---

## Références

- [Spring AI — guide de démarrage](https://docs.spring.io/spring-ai/reference/getting-started.html)
- [Spring AI — ChatClient](https://docs.spring.io/spring-ai/reference/api/chatclient.html)
- [Model Context Protocol — introduction](https://modelcontextprotocol.io/docs/getting-started/intro)
- [Spring AI 2.1.0 — annonce et compatibilité](https://spring.io/blog/2026/11/20/spring-ai-2-1-0-GA-available-now/)

Les versions de Spring Boot et de Spring AI évoluent. Le projet d’atelier documente les versions retenues et les paramètres fournisseur.
