// Note --> You can't create a secondary constructor along with the primary constructor

// class x constructor(a : Int , b:Int) { // Primary constructor
//    // The constructor keyword is just like a annotation without it you can also create a constructor
//     private var x = 0;
//    private var y = 0;
//
//    init { // Init block used to write the code of the constructor of a class
//        x = a;
//        y = b;
//    }
//
//    fun dis():Unit{
//        println(x);
//        println(y);
//    }
//}
//
//class y {
//    constructor(a : Int){  // Secondary constructor
//        println("I am a primary constructor ${a}");
//    }
//    constructor(a:Int, b :Int, c:Int ){ // Overloading the constructor
//        println("I am the constructor having more than two arguments ${a}${b}${c}")
//    }
//}


open class A () {
    constructor(a : Int):this(){ // Using secondary constructor with primary constructor it can happen only using this keyword.
        println("This is the constructor with an argument");
    }

   open fun avey(){
        println("This is method from the class A");
    }

}

class B :A(){
    fun vave(){
        println("This is method from the class B");

    }
    override fun avey(){ // For overriding a method you should open the method which has to overided.
       println("This is a overrided method of class a ");
    }

}




class Loops {
    companion object {
        var n =5 ; // companion object is used as the static keyword of java. As here is no static keyword.
        @JvmStatic
        fun main(args: Array<String>) {
            // Loops in kotlin

//            for(i in 0 until 10){
//                println(i);
//            }
//
//            for(i in 10 downTo 0){
//                println(i);
//            }
//                var obj = x(2,3);
//            println(obj.dis());
//            var obj2 = y(2,3,4);

//                println(n);
            var obj2 = B(); // With child class calling method of a parent class.
            obj2 .avey();
            obj2.vave();

//            var obj3 = A();
//            obj3.avey();

            

        }
    }
}