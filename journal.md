# Journal TP 2 - Arthur MARIE

# 1 — Un dépôt neuf
* Phrase exacte affichée par Git : "No commits yet"
* À propos de src/ : Git liste uniquement le dossier "src/" dans les "Untracked files", sans descendre jusqu'à "App.java".
* Contenu de .git/ : Il y a 9 entrées utiles (HEAD, config, description, hooks/, info/, objects/, refs/). Le fichier `HEAD` indique la branche courante, et `objects/` stocke le contenu.

# 2 — Le trajet d'un fichier, prédit puis vérifié

**Étape 3 : État de départ**
* Prédiction : untracked / untracked
* Réel : untracked (les 4 fichiers/dossiers apparaissent dans "Untracked files").

**Étape 4 : git add README.md**
* Prédiction : staged / unmodified
* Réel : staged (le fichier apparaît en "new file" sous "Changes to be committed").

**Étape 5 : Modification de README.md sans git add**
* Prédiction : staged / modified
* Réel : Le fichier apparaît DEUX fois. Une fois dans "Changes to be committed" (l'index) et une fois dans "Changes not staged for commit" (le répertoire de travail).

**Étape 6 : git commit "Ajoute le README"**
* Prédiction : modified / unmodified
* Réel : La version indexée part dans le commit. La version modifiée reste en rouge sous "Changes not staged for commit".

**Étape 7 : git add puis git commit "Complète le README"**
* Prédiction : unmodified / unmodified
* Réel : README.md n'apparaît plus du tout. Il est sécurisé dans le dépôt.

# 3 — La vue courte

**Explication des colonnes :**
* La 1ère colonne représente l'état du fichier dans l'Index (Staging area).
* La 2ème colonne représente l'état du fichier dans le Répertoire de travail (Working directory).

**Codes de mes fichiers (git status -s) :**
* `MM README.md` : Modifié dans l'index (M) ET modifié de nouveau dans le répertoire de travail (M).
* `A  pom.xml` : Added, il a été ajouté à l'index (A) mais n'a pas été modifié dans le répertoire de travail (vide).
* `?? journal.md` : Untracked, Git ne le suit pas encore.
* `?? src/` : Untracked, le dossier et son contenu ne sont pas suivis.

# 4 — Sortir de l'index

**Sortir de l'index sans perdre les modifications :**
* La commande indiquée par Git est : `git restore --staged <fichier>` (ex: `git restore --staged src/App.java`).
* Après cette commande, le fichier quitte l'index (Changes to be committed) et retourne dans la zone "Untracked files", sans que son contenu ne soit effacé du disque.

---
# Historique (git log --oneline)

5a14ec7 (HEAD -> master) Ajoute le reste des fichiers du projet
c3f3c90 Complète le README
5658b91 Ajoute le README