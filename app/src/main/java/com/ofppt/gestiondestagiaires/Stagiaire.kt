package com.ofppt.gestiondestagiaires

class Stagiaire(var nom:String, var prenom:String, var age:Int, var CNE:String) {
    var id:Int=0
    companion object{
        var cmp:Int = 0
    }
    init{
        cmp++
        id = cmp
        CNE = "V$id"
    }
    fun sePresenter(){
        println("Bonjour, je suis $prenom $nom , j'ai $age ans et mon CNE $CNE")
    }
    fun anniversaire(){
        age+=1
        println("Joyeux anniversaire $prenom ! Tu as maintenant $age ans.\"")
    }
}
fun main(){
    val Stagiaire = Stagiaire("mostafa","ettarchouch",28,"")
    Stagiaire.sePresenter()
    Stagiaire.anniversaire()
    Stagiaire.sePresenter()
}