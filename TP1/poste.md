# Poste - TP 01

## Étape 2 : version de Git
- Prédiction : non notée avant de lancer la commande
- Version réelle : git version 2.56.0.windows.4

## Étape 3 : terminal neuf
La commande est trouvée et renvoie git version 2.56.0.windows.4. Le PATH est bon, aucune correction n'a été nécessaire.

## Étape 5 : fichier de configuration global
Chemin : C:/Users/arthu/.gitconfig

```
$ git config --global --list --show-origin
file:C:/Users/arthu/.gitconfig	filter.lfs.clean=git-lfs clean -- %f
file:C:/Users/arthu/.gitconfig	filter.lfs.smudge=git-lfs smudge -- %f
file:C:/Users/arthu/.gitconfig	filter.lfs.process=git-lfs filter-process
file:C:/Users/arthu/.gitconfig	filter.lfs.required=true
file:C:/Users/arthu/.gitconfig	user.name=arthrima
file:C:/Users/arthu/.gitconfig	user.email=amarie.ing2028@esaip.org
file:C:/Users/arthu/.gitconfig	safe.directory=D:/Projet_WEB/Ferme du Pré/Ferme-duPre
file:C:/Users/arthu/.gitconfig	safe.directory=D:/Siteweb
file:C:/Users/arthu/.gitconfig	safe.directory=C:/Users/arthu/Ferme du pré/Siteweb
file:C:/Users/arthu/.gitconfig	safe.directory=C:/Users/arthu/Ferme du pré/Siteweb
file:C:/Users/arthu/.gitconfig	safe.directory=C:/Users/arthu/Ferme du pré/Siteweb
file:C:/Users/arthu/.gitconfig	credential.helper=libsecret
file:C:/Users/arthu/.gitconfig	alias.st=status -s
file:C:/Users/arthu/.gitconfig	alias.lg=log --oneline --graph --decorate --all
file:C:/Users/arthu/.gitconfig	init.defaultbranch=main
file:C:/Users/arthu/.gitconfig	core.editor=nano
```

## Étape 6 : branche par défaut et éditeur
- init.defaultBranch : main
- core.editor : nano

## Étapes 7 et 8 : valeur locale et valeur globale
```
$ git config --list --show-origin | grep user.email
file:C:/Users/arthu/.gitconfig	user.email=amarie.ing2028@esaip.org
file:.git/config	user.email=moi@autre-domaine.fr
$ git config user.email
moi@autre-domaine.fr
```
La règle, en une phrase : Git utilise la valeur du niveau le plus proche du dépôt, donc local l'emporte sur global, qui l'emporte sur system.

## Étape 9 : après git config --unset user.email
```
$ git config --list --show-origin | grep user.email
file:C:/Users/arthu/.gitconfig	user.email=amarie.ing2028@esaip.org
$ git config user.email
amarie.ing2028@esaip.org
```

## Étape 10 : core.autocrlf
```
$ git config --show-origin core.autocrlf
file:C:/Program Files/Git/etc/gitconfig	true
```
Ce que ce réglage change dans le fichier écrit sur le disque : avec true, Git écrit les fichiers texte avec des fins de ligne CRLF (Windows) sur le disque, et les reconvertit en LF quand on les ajoute au dépôt.
