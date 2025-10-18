// Higher-order functions take functions as parameters, or return a function.
fun higerOrderFunction(age: Int,name: String,coldDrinks: (bottle: String)->String){
    print("my name is Muhammad $name")
    print("and my age is $age but i like this cold drink ")
    print(coldDrinks("Pepsi"));
}
fun main(){
    higerOrderFunction(22,"munir",{bottle->"${bottle}"})
}
