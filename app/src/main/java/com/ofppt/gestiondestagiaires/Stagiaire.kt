package com.ofppt.gestiondestagiaires

data class Stagiaire(var nom:String, var prenom:String, var age:Int, var filiere: Filiere, var CNE:String,var notes:MutableList<Double>) {
    var id:Int=0
    companion object{
        var cmp:Int = 0
    }
    init{
        cmp++
        id = cmp
        CNE = "V$id"
    }
    fun calculerMoyenne():Double{
        var sum:Double=0.00
        var i = 1

        for(n in notes){
            sum+=n
            i+=1
        }
        return sum / i
    }


}
fun main(){
    val s1 = Stagiaire("mostafa","ettarchouch",28, Filiere.DEV,"",mutableListOf(12.3,14.00,15.00))
    println(s1)
    println(s1.calculerMoyenne())
    val s2 = s1.copy(CNE = "V3", filiere = Filiere.IA, notes = mutableListOf(17.00,13.30,10.00))
    println(s2)
    println(s2.calculerMoyenne())

}