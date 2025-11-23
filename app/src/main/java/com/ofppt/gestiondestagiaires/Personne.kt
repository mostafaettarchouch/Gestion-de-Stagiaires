package com.ofppt.gestiondestagiaires

abstract class Personne(var nom:String,var prenom:String) {
    var id:Int=0
    companion object{
        var cmp:Int = 0
    }
    init {
        cmp++
        id = cmp
    }
    fun dirBonjour(){
        println("Bonjour, je suis $nom $prenom ID : $id")
    }
    abstract fun afficherDetails():Unit
    open fun travailler(){
        println("Je fais mon travail.")
    }
}