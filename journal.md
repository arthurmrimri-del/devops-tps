le fichier .gitignore on voit bien que quand on force
l'ajout de dossier ou de fichier, il les ajoutes , meme si de base ils sont 
bloqué par le .gitignore



### quand je l'indexe

$ git st
A  build/sortie.bin
?? .gitignore
?? documentation.md


### quand j'enlève l'indexation 

$ git st
 M journal.md
?? .gitignore
?? documentation.md

### git attributes

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP3/inventaire (master)
$ git ls-files --eol script.sh
i/lf    w/lf    attr/                   script.sh

## Partie 2 : comitter , et corriger un commit 

Quand on fair le git diff, on voit bien les lines qui vont être mises dans le commit 

### amend 

c'etait # Date:      Mon Nov 9 11:28:06 2026 +0100 avant de faire le changement 

L'empreinte (le hash) du commit a complètement changé (elle est passée de `d628060` à `ec60275`). 
En réalité, `git commit --amend` ne modifie pas le commit en place : il crée un tout **nouveau** commit
qui remplace l'ancien dans l'historique en y fusionnant les modifications ou en changeant son message.
C'est pour cela que l'identifiant unique (le hash SHA-1) change.

### historique des graphes :

$ git diff HEAD~1 HEAD
diff --git a/journal.md b/journal.md
index 2b0dc9a..65fb5e1 100644
--- a/journal.md
+++ b/journal.md
@@ -19,6 +19,11 @@ $ git st
 ?? .gitignore
 ?? documentation.md

+### git attributes
+
+arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP3/inventaire (master)
+$ git ls-files --eol script.sh
+i/lf    w/lf    attr/                   script.sh

 ## Partie 2 : comitter , et corriger un commit

diff --git a/src/App.java b/src/App.java
index 975ee75..cec1da4 100644
--- a/src/App.java
+++ b/src/App.java
@@ -1,3 +1,3 @@
 // commit 1
 // commit 2
-
+// commit 3

