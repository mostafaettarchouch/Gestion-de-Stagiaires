package com.ofppt.gestiondestagiaires

 class Stagiaire(nom:String, prenom:String, var filiere: Filiere, var notes: MutableList<Double>,var niveau:Int):Personne(nom,prenom) {
    override fun afficherDetails() {
        println("test")
    }

     override fun travailler() {
         super.travailler()
     }
     fun ajouterNote(note:Double){
         notes.add(note)
     }
     fun calculerMoyenne(){
         var sum: Double=0.0
         var i : Int=1
         for(n in notes){
             sum+=n
             i++

         }
     }


}
