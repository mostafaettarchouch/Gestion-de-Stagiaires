package com.ofppt.gestiondestagiaires
/*
 Level 2 : Données Intelligentes & Choix Stricts
Concepts à utiliser :

enum class : Pour créer des types qui ont un nombre limité de valeurs possibles (ex: Jours de la semaine, États d'une commande, Filières).
data class : Une classe spéciale dédiée au stockage de données. Elle génère automatiquement pour toi les méthodes toString(), equals(), hashCode(), et copy().
Énoncé de l'exercice :

Créer une Enumération (Filiere) :

Crée une enum class nommée Filiere.
Elle doit contenir 3 constantes représentant les spécialités : DEV (Développement), RESEAU (Réseaux), IA (Intelligence Artificielle).
Créer une Data Class (Stagiaire) :

Crée une data class nommée Stagiaire (tu peux écraser celle du Level 1 ou en créer une nouvelle).
Propriétés du constructeur :
nom: String
prenom: String
cne: String
filiere: Filiere (le type que tu viens de créer)
notes: List<Double> (une liste de notes, ex: listOf(12.0, 15.5))
Ajouter une méthode de calcul :

Dans cette data class, ajoute une fonction calculerMoyenne(): Double.
Elle doit retourner la moyenne des notes. (Indice : tu peux utiliser la fonction .average() sur la liste, ou faire la somme divisée par la taille).
Dans le main() :

Instanciation : Crée un premier stagiaire s1 (ex: "Ahmed", filière DEV, avec 3 notes).
Test du toString() : Fais un println(s1). Observe ce qui s'affiche (c'est la magie de la data class).
Test du copy() : Crée un s2 en utilisant s1.copy(...). Change uniquement la filière pour IA et le CNE. (Cela crée un clone modifié sans toucher à l'original).
Test de l'égalité : Crée un s3 qui a exactement les mêmes données que s1. Fais println(s1 == s3). Le résultat doit être true (car data class compare le contenu, pas la référence mémoire).

 */
