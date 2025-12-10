//interface add{  // Declaration of a Interface .
//    fun addition(a : Int , b :Int);
//    fun  void();
//
//}

//class apply():add{ // Inheriting a interface and dont use the constructor as the interface don't have constructor
//   override fun addition(a :Int , b : Int){
//        println("The sum is : ${a+b}");
//    }
//    override fun void(){
//        println("This is a void method tabhi kuch nahi dera");
//    }
//    fun original(){
//        println("This is method of class apply");
//    }
//}

enum class days(var holiday : Boolean = false){
    Sunday(true),
    Monday ,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday;


}

class Interfaces {
    companion object{
        @JvmStatic
     fun main(args : Array<String>){
//        uncomment them with class and interface    var ax = apply();
//            ax.addition(2,3);
//            ax.original();
        for(day in days.values()){
            if(day.holiday){
                println(" " + day + " is a holiday");
            }
        }


        }
    }
}