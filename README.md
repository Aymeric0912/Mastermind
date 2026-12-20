# Mastermind

Jeu de Mastermind en Java, jouable dans la console ou dans une fenêtre graphique.

## Contexte

Projet réalisé en décembre 2026 à l'EPF (campus de Montpellier), dans le cours Numérique 3, partie Conception et Programmation Objet.

Nous l'avons développé à trois, en partageant le code sur GitHub. Ce dépôt est une copie du [dépôt d'origine du groupe](https://github.com/BenjiGusEPF/Mastermind), avec tout son historique.

| Membre | Partie principale |
|---|---|
| Aymeric Polito | Modèle : `Combinaison`, `Essai`, `Resultat`, et programmes de vérification |
| Maxime Brunier | Modèle : `Evaluateur`, `Partie`, et version console |
| Benjamin Gustave | Création du projet et interface graphique |

## Objectifs

- Programmer les règles du Mastermind avec des classes simples.
- Séparer les règles du jeu de l'affichage, pour que la console et la fenêtre utilisent le même modèle.
- Travailler à plusieurs sur un même dépôt avec Git et GitHub.

## Règles du jeu

L'ordinateur choisit une combinaison secrète de 4 couleurs parmi 6. La même couleur peut apparaître plusieurs fois. Le joueur a 10 essais pour la trouver.

| Lettre | R | B | V | J | O | M |
|---|---|---|---|---|---|---|
| Couleur | Rouge | Bleu | Vert | Jaune | Orange | Mauve |

Après chaque essai, le jeu affiche :

- **BP** (bien placés) : bonne couleur à la bonne place ;
- **MP** (mal placés) : bonne couleur à la mauvaise place.

Exemple : si le secret est `R B R V`, la proposition `B R R R` donne 1 BP et 2 MP.

## Fonctionnalités réalisées

- Tirage au hasard de la combinaison secrète.
- Contrôle de la saisie : minuscules et espaces acceptés, proposition incorrecte refusée sans perdre d'essai.
- Calcul des pions bien placés et mal placés, y compris quand une couleur est répétée.
- Historique des essais affiché sur un plateau de 10 lignes.
- Détection de la victoire et de la défaite. Le secret reste caché jusqu'à la fin de la partie.
- Version console, avec un mode démonstration où le secret est toujours `RBRV`.
- Version graphique : boutons de couleur, retrait du dernier pion, validation et nouvelle partie.

## Organisation du code

```
src/mastermind/
├── modele/    règles du jeu, sans affichage
├── console/   version console
└── ihm/       version graphique (Swing)
```

| Classe | Rôle |
|---|---|
| `Combinaison` | Représente 4 couleurs, vérifie une saisie, tire un secret |
| `Evaluateur` | Compare une proposition au secret |
| `Resultat` | Contient les nombres de BP et de MP |
| `Essai` | Associe une proposition à son résultat |
| `Partie` | Gère les essais et l'état de la partie |
| `PionGraphique`, `LigneGraphique` | Affichent un pion et une ligne du plateau |
| `FenetreJeu` | Fenêtre principale du jeu |

Les classes dont le nom commence par `Verification` sont de petits programmes qui testent le modèle et l'affichage.

## Technologies utilisées

- Java (projet configuré pour le JDK 26)
- Swing pour l'interface graphique
- Apache NetBeans
- Git et GitHub

## Lancer le projet

1. Cloner le dépôt :

   ```
   git clone https://github.com/Aymeric0912/Mastermind.git
   ```

2. Ouvrir le dossier dans NetBeans avec **File > Open Project**.
3. Lancer le projet avec **Run Project** : la fenêtre de jeu s'ouvre.

Pour la version console, faire un clic droit sur `Mastermind_Gustave_Polito_Brunier.java`, puis **Run File**. Le mode démonstration s'active avec l'argument `-demo`.
