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
