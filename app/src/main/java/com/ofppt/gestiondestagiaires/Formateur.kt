package com.ofppt.gestiondestagiaires

open class Formateur(nom:String, prenom:String, var matiere:String, var salaire:Double):Personne(nom,prenom) {

    override fun afficherDetails() {
        println("")
    }
    override fun travailler(){
        println("Je suis $prenom, je dispense le cours de $matiere.")
    }
    open fun augmenterSalaire(pourcentage:Double){
        salaire = salaire+(salaire*pourcentage)
    }
}