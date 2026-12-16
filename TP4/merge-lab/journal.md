# Le journal du TP4 pour le Merge

## étape 1 : faire le dossier pour commencer le TP4 : 

On fait un dossier dans le TP4 "merge-lab", et dedans on met un git init pour le github.

## étape 2 : faire un premier switch dans une branch :

```
git switch -c feature-a, ajoutez une ligne, commitez.
```
Cette commande permet de créer une branch a coté du main. On met la balise -c pour pouvoir créer cette nouvelle branch au cas ou elle n'existait pas.

## étape 3 : revenir sur le main et faire le merge

Apres avoir fait un commit dans la branch feature-a, on va aller dnas le main puis faire un :
```
git switch main
```
```
git merge feature-a
```


Prédiction (commit de fusion ou non) : non notée avant de lancer la commande.

avant de fairfe la commande on devait regarder si il y avait des choses en attente:

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git lg
* b4a6a0c (feature-a) Commitez le fichier txt dans la branch feature-a
* ee6f117 (HEAD -> main) Commit de la question 1 du Socle

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$


arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git log
commit ee6f1179ba6e429b1211314a75ef07efaadeb74b (HEAD -> main)
Author: arthrima <amarie.ing2028@esaip.org>
Date:   Fri Nov 13 11:04:54 2026 +0100

    Commit de la question 1 du Socle

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$

```
On voit bine que l'on est sur le main mais qu'il y a un petit commit dans le feature-a qui a été fait.


Après avoir fait le merge :

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git merge feature-a
Updating ee6f117..b4a6a0c
Fast-forward
 fichier.txt | 5 +++++
 1 file changed, 5 insertions(+)

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git lg
* b4a6a0c (HEAD -> main, feature-a) Commitez le fichier txt dans la branch feature-a
* ee6f117 Commit de la question 1 du Socle

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$
```
## On va avoir une Fast Forwarding parce que le Main n'avait pas de modification donc on passe direct a une autre version.

![alt text](image.png)


## étape 5 : la fusion de 2 commits dnas des versions différentes.

![alt text](image-1.png)

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$  git cat-file -p HEAD | grep parent
parent 80a09a04deb885adcb3d56efe3549053c25091f6
parent 8a004092d01b0c42cd439d09509c4f654a925623

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$  git log --oneline --graph --all
*   ef898c7 (HEAD -> main) Merge branch 'feature-b'
|\
| * 8a00409 (feature-b) feature b
| * 301c771 Fichier txt de la feature-b
* | 80a09a0 un commit sur main, sur un autre fichier
* | 85a13fd test'=
|/
* b4a6a0c (feature-a) Commitez le fichier txt dans la branch feature-a
* ee6f117 Commit de la question 1 du Socle

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$
```

### étape 6 : combien de parents ?

Le commit de fusion a 2 parents : 80a09a0 (le dernier commit du main) et 8a00409 (le dernier commit de feature-b).

## étape 8 : fusion de deux commit sur la meme ligne.

J'ai fais l erreur de pas mettre sur la meme ligne les changements.

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git switch feature-c
Switched to branch 'feature-c'

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (feature-c)
$ nano fichier.txt

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (feature-c)
$ git add fichier.txt

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (feature-c)
$ git commit -m "commit du feature-c pour le ficheir txt sur la meme ligne"
[feature-c 30fee9f] commit du feature-c pour le ficheir txt sur la meme ligne
 1 file changed, 1 insertion(+)

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (feature-c)
$ git switch main
Switched to branch 'main'

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ nano fichier.txt

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git add fichier.txt

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git commit -m "commmit du main avec modif sur la meme ligne que feature-c"
[main aa72e9b] commmit du main avec modif sur la meme ligne que feature-c
 1 file changed, 1 insertion(+)

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$
```

### apres la fusion :

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git merge --no-ff feature-c
Auto-merging fichier.txt
CONFLICT (content): Merge conflict in fichier.txt
Automatic merge failed; fix conflicts and then commit the result.

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$ cat fichier.txt
# fichier que je me fais pour faire un commit pour l'étape 1

ligne 1
ligne 2
ligne 3

# ligne dans le switch dans feature-a

ligne 1


# ligne dans le main , mais il y aura une branch différente avec le branch-b

ligne 1



#ligne dans le switch dans featur-b

ligne 1

# feature-b

<<<<<<< HEAD
# je ne comprends pas trop la que le fichier soit pas le meme comme en C, je pense que c'est la meme ligne par rapport a la ligne du style "ligne 13"
# voila la modification du main a la ligne 25.
=======
# modification coté feature-c
# ok c est la bonne modification sur la ligne 25
>>>>>>> feature-c

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$
```
### La on voit bien que sur la meme ligne on a le fameux conflit.

```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$ git add
Nothing specified, nothing added.
hint: Maybe you wanted to say 'git add .'?
hint: Disable this message with "git config set advice.addEmptyPathspec false"

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$ git add .

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$ git merge --no-ff feature-c
fatal: You have not concluded your merge (MERGE_HEAD exists).
Please, commit your changes before you merge.

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main|MERGING)
$ git commit -m "merge final entre le feature-c et le main en ayant enlevé les conflits"
[main 08aaa7c] merge final entre le feature-c et le main en ayant enlevé les conflits

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$
```
```
arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$ git log --oneline --graph --all
*   08aaa7c (HEAD -> main) merge final entre le feature-c et le main en ayant enlevé les conflits
|\
| * 30fee9f (feature-c) commit du feature-c pour le ficheir txt sur la meme ligne
| * 62939c5 modification fichier en feature-c
* | aa72e9b commmit du main avec modif sur la meme ligne que feature-c
* | 5297365 le commit du main par rapport au feature-c
|/
*   ef898c7 Merge branch 'feature-b'
|\
| * 8a00409 (feature-b) feature b
| * 301c771 Fichier txt de la feature-b
* | 80a09a0 un commit sur main, sur un autre fichier
* | 85a13fd test'=
|/
* b4a6a0c (feature-a) Commitez le fichier txt dans la branch feature-a
* ee6f117 Commit de la question 1 du Socle

arthu@4rthur UCRT64 ~/OneDrive - Groupe ESAIP/ING_4/DevOps/TP4/merge-lab (main)
$
```

### étape 10 : terminer la fusion

- La commande qui termine la fusion est git commit (ou git merge --continue), après avoir enlevé les marqueurs et fait git add fichier.txt.
- Si on oublie git add, Git refuse le commit parce que le fichier est encore noté en conflit dans l'index :

```
error: Committing is not possible because you have unmerged files.
fatal: Exiting because of an unresolved conflict.
```

### étape 11 : les deux parents du commit de fusion

Le commit 08aaa7c a pour parents aa72e9b (main) et 30fee9f (feature-c).

## étape 12 : learngitbranching, niveau 4 

![alt text](image-2.png)

- Les commandes du niveau 4 :

```
git switch -c bugFix
git commit
git switch main
git commit
git switch bugFix
git rebase main
```

- Ce qu'on retient sur rebase :

  Il déplace et rejoue les commits d'une branche au sommet d'une autre pour créer un historique

  parfaitement linéaire (en ligne droite), sans commit de fusion.

- Pourquoi C2 devient C2' :

  C'est un tout nouveau commit : comme son parent a changé, son empreinte (hash SHA) a
  obligatoirement changé aussi.

- Quand ne pas rebaser :

  Il ne faut jamais rebaser des commits déjà partagés sur une branche publique (comme main), car
  réécrire un historique commun perturbe le travail des autres.
