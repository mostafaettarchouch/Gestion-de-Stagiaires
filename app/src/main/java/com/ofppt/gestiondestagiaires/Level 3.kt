package com.ofppt.gestiondestagiaires
/*
Énoncé (Level 3 — Abstraction & Héritage)

Créer une classe abstraite Personne
Nom : Personne (abstract class)
Propriétés (constructeur primaire) :
val id: Int (immutable)
var nom: String
var prenom: String
Méthodes :
fun direBonjour(): Unit — méthode concrète qui affiche "Bonjour, je suis [prenom] [nom] (id=[id])".
abstract fun afficherDetails(): Unit — méthode abstraite que chaque sous-classe doit implémenter.
open fun travailler(): Unit — méthode par défaut (open) qui affiche "Je fais mon travail." ; pourra être overridée.
Remarques :

Utilise protected si tu as besoin d’un champ accessible uniquement par les sous-classes.
Fournis une toString ou laisse Kotlin en générer une si data class non utilisée (ici on veut abstract → pas data class).
Créer deux classes qui héritent de Personne a) Stagiaire : inherits Personne
Propriétés supplémentaires :
var filiere: Filiere (utilise l’enum du level 2 : DEV, RESEAU, IA)
var notes: MutableList<Double> (modifiable)
var niveau: Int (starting at 1)
Implémentations :
override fun afficherDetails() : affiche filière, moyenne des notes et niveau.
override fun travailler() : affiche "Je suis [prenom], j'étudie et je fais des exercices."
fun ajouterNote(note: Double) : ajoute une note à la liste (ici ne gère pas encore l’exception, Level 5 le fera).
fun calculerMoyenne(): Double
b) Formateur : inherits Personne

Propriétés supplémentaires :
var matiere: String
var salaire: Double (private ou protected)
Implémentations :
override fun afficherDetails() : affiche la matière et un surnom éventuel.
override fun travailler() : affiche "Je suis [prenom], je dispense le cours de [matiere]."
open fun augmenterSalaire(pourcentage: Double) : augmente le salaire de x% (méthode open pour permettre spécialisation future)
Polymorphisme & Collection
Dans main(), crée plusieurs instances :
2 Stagiaires (avec quelques notes)
2 Formateurs
Mets-les dans une List<Personne> (ou MutableList).
Parcours la liste et pour chaque Personne :
appelle direBonjour()
appelle afficherDetails()
appelle travailler()
Vérifie que chaque implémentation affichée correspond bien au type concret.
Utiliser super et comportements partagés
Dans au moins une sous‑classe, fais appel à super.travailler() avant d’ajouter un message spécifique. Exemple : dans Formateur.travailler(), appelle super.travailler() puis affiche un message additionnel.
Modèle d’évolution (option pour aller plus loin)
Implémente une méthode dans Stagiaire fun passerNiveau(): Boolean qui :
si moyenne >= 12 et niveau < 3 → niveau++ et retourne true (réussite), sinon retourne false.
Utilise cette logique dans main pour montrer l’évolution d’un stagiaire.
Contraintes / Bonnes pratiques

Ne fais pas de data class pour Personne (elle est abstraite). Pour Stagiaire et Formateur, tu peux rester des classes normales ou data class si tu veux bénéficier de copy()/toString() — mais attention: data class ne peut pas être open/abstract.
Range les propriétés immutables en val, mutables en var.
Utilise override explicitement pour toutes les méthodes héritées.
Si tu dois exposer le salaire pour tests, crée une méthode getSalaire() ou une propriété read-only (val) exposée.
Signatures attendues (exemples)

abstract class Personne(val id: Int, var nom: String, var prenom: String)

fun direBonjour()
abstract fun afficherDetails()
open fun travailler()
class Stagiaire(id: Int, nom: String, prenom: String, var filiere: Filiere, var notes: MutableList<Double>, var niveau: Int = 1) : Personne(id, nom, prenom) { ... }

class Formateur(id: Int, nom: String, prenom: String, var matiere: String, private var salaire: Double) : Personne(id, nom, prenom) { ... }

Scénarios de test à effectuer (dans main)

Création et affichage
Crée stagiaire s1 = Stagiaire(1, "A", "B", Filiere.DEV, mutableListOf(12.0, 15.0))
Crée formateur f1 = Formateur(10, "C", "D", "Kotlin", 12000.0)
println(s1.calculerMoyenne()) → 13.5
Appelle s1.direBonjour(), s1.afficherDetails(), s1.travailler()
Polymorphisme
val liste: List<Personne> = listOf(s1, f1, ...)
boucle : pour chaque p appelle p.direBonjour(); p.afficherDetails(); p.travailler();
super() et override
Dans Formateur.travailler(), appelle super.travailler() puis un message supplémentaire.
Vérifie la sortie pour la présence des deux lignes.
Passage de niveau
Simule s1.ajouterNote(18.0); appelle s1.calculerMoyenne(); tente s1.passerNiveau(); affiche le nouveau niveau.
Erreurs courantes à éviter

Oublier override → Kotlin lève une erreur de compilation.
Faire data class pour une classe destinée à être étendue (data classes sont finales par défaut).
Mettre des champs modifiables en val par erreur.
Accéder aux membres private du parent (utilise protected si nécessaire).
Ne pas appeler le constructeur parent correctement (Personne(...)).
Indices si tu bloques

Pour calculer la moyenne : notes.average() renvoie Double ou 0.0 si la liste est vide (mais attention : average() sur une liste vide lance IllegalState? — vérifie). (Remarque : en Kotlin, average() sur une collection vide renvoie NaN; tu peux protéger avec if notes.isEmpty() return 0.0)
Pour utiliser super.travailler() : override fun travailler() { super.travailler(); println("...") }
Livrable attendu (ce que tu colles ici)

Ton fichier Kotlin (ou le code de main) avec les classes.
Un court message indiquant si la compilation s’est bien déroulée et si les sorties sont celles attendues.
Si tu as des erreurs ou comportements inattendus, colle la stacktrace / le code et je t’aide.
 */
