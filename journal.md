# Journal TP 03 — Opérations courantes (local)
**Auteur :** Arthur MARIE  
**Dépôt :** `inventaire`  
**Date :** 13 Novembre 2026  

---

## Socle

### Étape 1 & 2 — Fichiers exclus (`.gitignore`)

Création des fichiers `build/sortie.bin` et `config.local`.  
Mise en place du fichier `.gitignore` contenant :
```text
# dossier build
build/
# fichier local
*.local
```

Vérification avec `git status` : les dossiers `build/` et le fichier `config.local` n'apparaissent plus dans la liste des fichiers non suivis.

### Étape 3 — Forcer l'ajout et rôle du `.gitignore`

Indexation de force de `build/sortie.bin` :
```
$ git add -f build/sortie.bin
$ git status -s
A  build/sortie.bin
```
Puis retrait de l'index avec `git restore --staged build/sortie.bin` :
```
$ git restore --staged build/sortie.bin
```

***A partir d'ici c'est de l'IA, je pensais qu'il fallait tout le TP3 pour le TP4***

**En une phrase :** `.gitignore` empêche l'indexation accidentelle (via `git add .` ou `git add <fichier>`) des fichiers et dossiers non suivis correspondant aux motifs configurés, mais il n'empêche pas leur ajout forcé explicite avec l'option `-f` (`git add -f`) et ne s'applique pas aux fichiers qui ont déjà été commités auparavant.

---

### Étape 4 — Dossier vide et convention `.gitkeep`

Création du dossier `logs/` et ajout du fichier `logs/.gitkeep`.

> **Pourquoi `.gitkeep` est nécessaire :**  
> Git est un gestionnaire de contenu qui ne suit que des fichiers (blobs) et des arborescences menant à des fichiers (trees). Un dossier vide sans fichier n'a pas d'existence propre dans l'index ou l'historique de Git. La convention communautaire `.gitkeep` (fichier vide placé dans le dossier) permet d'indexer ce fichier et donc de forcer Git à conserver et versionner la structure du dossier `logs/`.

---

### Étape 5 — Attributs et fins de ligne (`.gitattributes`)

Création du fichier `.gitattributes` avec la règle suivante :
```text
*.sh text eol=lf
```
Création du fichier `script.sh` puis commit.  
Vérification avec `git ls-files --eol script.sh` :
```text
i/lf    w/lf    attr/text eol=lf        script.sh
```

**Explication des colonnes :**
* `i/lf` (**Index**) : Indique que la fin de ligne stockée dans l'index Git est normalisée en `LF` (format Unix).
* `w/lf` (**Working tree**) : Indique que la fin de ligne présente dans le fichier de l'espace de travail local est `LF`.
* `attr/text eol=lf` (**Attributs**) : Indique la directive active issue du `.gitattributes` forçant le traitement texte avec fin de ligne LF.

---

### Étape 6 & 7 — Committer et corriger un commit (`git commit --amend`)

Mes trois premiers commits sur `src/App.java` mélangeaient plusieurs fichiers et leurs messages étaient peu clairs. J'ai donc refait l'exercice le 13 décembre 2026 sur `src/Inventaire.java` (le même fichier, renommé à l'étape 12), avec un seul changement par commit et `git diff --staged` avant chacun :
```text
15394cc Ajoute la liste des articles
0b58ed1 Ajoute la recherche par code
510975e Affiche le nombre réel d'articles
```

**Prédiction avant `git commit --amend` :**
* Non notée avant de lancer la commande.
* Commit d'origine : lundi 9 novembre 2026 à 11:28:06 ; amend : 11:28:58.

**Comparaison avant et après amend :**
* Empreinte avant amend : `d628060` (message : `"ce st le derneir commit3"`)
* Empreinte après amend : `ec60275` (message corrigé : `"c'est le dernier commit 3"`)

> **Que s'est-il passé ?**  
> Dans Git, les objets commit sont strictement immuables : l'identifiant SHA-1 est calculé à partir de la somme de contrôle de l'ensemble de ses métadonnées (arbre des fichiers, hash du commit parent, nom et email de l'auteur, date, message de commit). Modifier le message via `git commit --amend` ne modifie donc pas le commit existant, mais crée un tout nouveau commit avec une nouvelle empreinte qui remplace l'ancien au sommet de la branche. L'ancien commit reste orphelin mais traçable dans le journal de références (`git reflog`).

---

### Étape 8 — Historique en graphe et différence des commits

Commande pour afficher l'historique en graphe :
```bash
git log --oneline --graph --decorate --all
```

Différence entre les deux derniers commits :
```bash
git diff HEAD~1 HEAD
```

---

## Approfondissement

### Étape 9 — Suppression d'un fichier avec `rm`

Création et commit de `doc/brouillon.md` :
```bash
$ git commit -m "Ajoute le fichier doc/brouillon.md"
```
Suppression du fichier avec la commande système `rm` (ou `Remove-Item` sous PowerShell) :
```bash
$ git status
On branch master
Changes not staged for commit:
  (use "git add/rm <file>..." to update what will be committed)
  (use "git restore <file>..." to discard changes in working directory)
	deleted:    doc/brouillon.md
```

> **Que faut-il faire de plus pour que la suppression entre dans le prochain commit ?**  
> La commande système `rm` ne supprime le fichier que dans le répertoire de travail (Working Tree). Pour que cette suppression entre dans le prochain commit, il faut obligatoirement l'indexer dans la Staging Area, soit avec `git add doc/brouillon.md`, soit avec `git rm doc/brouillon.md`.

---

### Étape 10 — Suppression avec `git rm`

Création et commit de `doc/notes.md`. Suppression avec `git rm doc/notes.md` :
```bash
$ git rm doc/notes.md
rm 'doc/notes.md'

$ git status
On branch master
Changes to be committed:
  (use "git restore --staged <file>..." to unstage)
	deleted:    doc/notes.md
```

> **Comparaison avec l'étape 9 : qu'est-ce que `git rm` fait en une seule commande ?**  
> `git rm` réalise deux opérations en un seul geste : il supprime le fichier physiquement de l'espace de travail (Working Tree) ET enregistre directement cette suppression dans l'Index (Staging Area). La suppression apparaît donc immédiatement prête à être validée sous `Changes to be committed`, sans nécessiter un `git add` supplémentaire.

---

### Étape 11 — Cesser de suivre un fichier sans le supprimer du disque (`git rm --cached`)

Scénario : `build/sortie.bin` a été forcé et commité (`git add -f build/sortie.bin`).  
Pour le retirer du suivi de version tout en le conservant physiquement sur le disque :
```bash
$ git rm --cached build/sortie.bin
rm 'build/sortie.bin'

$ git commit -m "Cesse de suivre build/sortie.bin"
[master 1badfb7] Cesse de suivre build/sortie.bin

$ git status
On branch master
nothing to commit, working tree clean
```

> **Option et ce qu'elle laisse derrière elle :**  
> L'option est `--cached` (`git rm --cached <fichier>`).  
> Elle supprime le fichier de l'Index (Staging Area) et des commits futurs, mais le **laisse intact sur le disque** dans le répertoire de travail. Comme `build/` est listé dans `.gitignore`, le fichier redevient automatiquement ignoré et n'apparaît plus du tout dans `git status`.

---

### Étape 12 — Renommage avec `git mv`

Renommage de `src/App.java` en `src/Inventaire.java` :
```bash
$ git mv src/App.java src/Inventaire.java
$ git status -s
R  src/App.java -> src/Inventaire.java
```

> **Git parle-t-il d'un renommage, ou d'une suppression plus d'un ajout ?**  
> Git indique explicitement un renommage avec la lettre `R` dans la première colonne (Index). `git mv` renomme le fichier sur le disque et indexe l'opération en associant l'ancien et le nouveau chemin avec le même identifiant de contenu (blob SHA).

---

### Étape 13 — `git diff` vs `git diff --staged`

1. Modification de `src/Inventaire.java` non indexée :
   * `git diff` affiche les lignes ajoutées/modifiées.
2. Après indexation (`git add src/Inventaire.java`) :
   * `git diff` n'affiche plus rien (sortie vide).
   * `git diff --staged` affiche la modification prête à être commitée.

> **Ce que compare chacune des deux commandes :**  
> * `git diff` compare le **répertoire de travail (Working Tree)** avec **l'Index (Staging Area)**. Elle montre ce qui est modifié localement mais pas encore indexé.  
> * `git diff --staged` (ou `git diff --cached`) compare **l'Index (Staging Area)** avec le dernier commit (**HEAD**). Elle montre ce qui est prêt à être intégré dans le prochain commit.

---

### Étape 14 & 15 — Annuler selon la zone

* **Étape 14 — Annuler une modification non indexée :**
  ```bash
  git restore src/Inventaire.java
  ```
  *(Historiquement : `git checkout -- src/Inventaire.java`)*  
  Git recopie la version présente dans l'Index vers le répertoire de travail.

* **Étape 15 — Annuler l'indexation seulement (conserver la modification locale) :**
  ```bash
  git restore --staged src/Inventaire.java
  ```
  *(Historiquement : `git reset HEAD src/Inventaire.java`)*  
  Git recopie la version du dernier commit (HEAD) vers l'Index, sans toucher au répertoire de travail.

---

### Étape 16 — Tableau récapitulatif des annulations

| Je veux annuler… | Commande | Ce que je perds |
| --- | --- | --- |
| **une modification non indexée** | `git restore <fichier>` | Les modifications apportées au fichier dans le répertoire de travail depuis la dernière indexation (perte définitive et irrécupérable). |
| **une indexation** | `git restore --staged <fichier>` | Rien du tout : le fichier sort de la zone de staging pour redevenir une modification non indexée ; le code sur le disque reste intact. |
| **le message du dernier commit** | `git commit --amend -m "Nouveau message"` | L'ancien message de commit ainsi que le commit d'origine dans la branche courante (remplacé par un nouveau commit ; l'ancien reste accessible temporairement dans le `reflog`). |

---

### Étape 17 — Mettre de côté avec le stash

Modifications successives et empilement :
```bash
# Modification de README.md
$ git stash push -m "essai A"
Saved working directory and index state On master: essai A

# Modification de src/Inventaire.java
$ git stash push -m "essai B"
Saved working directory and index state On master: essai B

$ git stash list
stash@{0}: On master: essai B
stash@{1}: On master: essai A
```

---

### Étape 18 — Prédiction et `git stash pop`

* **Date et heure de la prédiction :** Vendredi 13 Novembre 2026 à 10:31
* **Prédiction :**
  * Le stash étant une pile LIFO (*Last In, First Out*), l'essai qui va ressortir est le sommet de la pile, soit **`essai B`** (`stash@{0}`).
  * L'essai qui restera dans la pile sera **`essai A`**, et après dépilement du premier, il prendra le nom **`stash@{0}`**.

**Exécution et constat :**
```bash
$ git stash pop
On branch master
Changes not staged for commit:
	modified:   src/Inventaire.java
Dropped refs/stash@{0} (6002ea991debeed025acdd7917c2d491101d4b1b)

$ git stash list
stash@{0}: On master: essai A
```
* **Écart avec la prédiction :** Aucun écart, la prédiction est exactement vérifiée. `essai B` a été dépilé et réappliqué, et `essai A` est devenu `stash@{0}`.

---

### Étape 19 — `git stash apply` vs `git stash pop`

Application du second essai avec `git stash apply` :
```bash
$ git stash apply
On branch master
Changes not staged for commit:
	modified:   README.md

$ git stash list
stash@{0}: On master: essai A
```

> **Quelle différence entre `apply` et `pop` ?**  
> * `git stash pop` applique les modifications du stash sur le répertoire de travail **ET supprime** immédiatement l'entrée correspondante de la pile de stash (équivalent à un `apply` suivi d'un `drop`).  
> * `git stash apply` applique les modifications sur le répertoire de travail **MAIS conserve** l'entrée dans la pile de stash, permettant de la réutiliser ultérieurement.

Vidage de la pile :
```bash
$ git stash clear
$ git stash list
# (pile vide)
```

---

### Étape 20 — Configuration des alias

Configuration des alias pratiques :
```bash
git config --global alias.st "status -s"
git config --global alias.lg "log --oneline --graph --decorate --all"
```

---

### Étape 21 — Sortie de `git lg`

```text
* 510975e (HEAD -> master) Affiche le nombre réel d'articles
* 0b58ed1 Ajoute la recherche par code
* 15394cc Ajoute la liste des articles
* 5b34729 Ajoute le contenu de pom.xml et de la classe Inventaire
* f69fe9b Complète le journal.md pour le TP 03
* d4f0edf Renomme App.java en Inventaire.java
* 1badfb7 Cesse de suivre build/sortie.bin
* c44f0f8 Ajoute build/sortie.bin par erreur
* c5ee646 Supprime doc/notes.md
* 8072ebf Ajoute doc/notes.md
* 99e2f79 Supprime doc/brouillon.md
* cd7866d Ajoute le fichier doc/brouillon.md
* 5917839 Corrige le placement de .gitattributes et logs/.gitkeep
* 32c311f partie Socle terminé
* 68b68e2 c'est le dernier commit 1
* f968bea Partie 1 socle du cours
* f1e2cd0 Ajoute une méthode d'affichage
* 2d6b5ed Ajoute du fichier commit 2
* e5a0c0b Ajoute du fichier vide
* 5a14ec7 (main) Ajoute le reste des fichiers du projet
* c3f3c90 Complète le README
* 5658b91 Ajoute le README
```

---

## Pour aller plus loin (Optionnel)

1. **Stash d'un fichier non suivi (jamais indexé) :**  
   * Par défaut, un simple `git stash` ignore les fichiers non suivis (*untracked files*), affichant `No local changes to save`.  
   * Avec `git stash push -u` (ou `--include-untracked`), Git inclut également les fichiers non suivis dans la sauvegarde du stash et nettoie complètement l'espace de travail.

2. **Restauration depuis un commit antérieur (`git restore --source=HEAD~n <fichier>`) :**  
   * Lancer `git restore --source=HEAD~1 src/Inventaire.java` : comme à `HEAD~1` le fichier s'appelait encore `src/App.java`, le chemin `src/Inventaire.java` n'existait pas dans l'arbre source de `HEAD~1`. Git interprète donc cette restauration en supprimant `src/Inventaire.java` du répertoire de travail local. Pour récupérer le contenu antérieur au renommage de l'étape 12, il faut cibler son ancien nom avec `--source=HEAD~1 src/App.java`.
