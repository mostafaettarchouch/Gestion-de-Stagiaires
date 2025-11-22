package com.ofppt.gestiondestagiaires
/*
Level 1 : Les Fondations (Class, Properties, Methods)
Objectif : Créer une classe simple pour représenter un stagiaire et manipuler ses informations de base.

Énoncé de l'exercice :

Crée une classe nommée Stagiaire.
Cette classe doit avoir les propriétés (champs) suivantes dans son constructeur principal :
nom (String) : modifiable.
prenom (String) : modifiable.
age (Int) : modifiable.
cne (String) : non modifiable (C'est l'identifiant unique de l'étudiant).
Ajoute une méthode sePresenter() :
Elle ne retourne rien (Unit).
Elle doit afficher dans la console une phrase type : "Bonjour, je suis [Prenom] [Nom], j'ai [Age] ans et mon CNE est [CNE]."
Ajoute une méthode anniversaire() :
Cette méthode n'a pas de paramètres.
Elle doit augmenter l'âge du stagiaire de +1.
Elle doit afficher un message : "Joyeux anniversaire [Prenom] ! Tu as maintenant [Nouvel Age] ans."
Dans la fonction main() :
Crée un objet Stagiaire avec tes propres informations.
Appelle sePresenter().
Appelle anniversaire().
Appelle à nouveau sePresenter() pour vérifier que l'âge a bien changé.
Concepts clés à utiliser :

class
var (pour ce qui change) vs val (pour ce qui ne change pas)
Le constructeur primaire ( ... ) juste après le nom de la classe.
String Templates (utiliser $nomVariable dans les chaines de caractères).

 */
