//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*fun main () {
    val count: Int = 2
    println(count)
}*/
/*fun main (){
    val unreadCount = 5
    val readCount = 1000
    println("You have ${unreadCount + readCount} total messages in your box.")
} */
/*fun main() {
    var cartTotal = 0
    println("total: $cartTotal")
    cartTotal = 20
    println("Total: $cartTotal")
}*/
/*fun main() {
    var count = 10
    println("You have $count unread messages.")
    count--
    println("You have $count unread messages.")
}
// ACTUALIZE VARIABLES EN KOTLIN
*/

/* USO DEL DOUBLE
fun main() {
    val trip1 = 3.20 //VARIABLE TRIP 1, de variable double
    val trip2 = 4.10 //VARIABLE TRIP 2, de variable double y con val no cambial su valor
    val trip3 = 1.72 //VARIABLE TRIP 3, de variable double
    //val totalTripLength: Double = 0.0 // Variable initialization en 0.0
    val totalTripLength: Double = trip1 + trip2 + trip3
    println("$totalTripLength miles left to destination")
}*/
/*// Uso String
fun main() {
    val nextMeeting = "Next meeting: " //Variable string
    val date = "January 1 " //Variable string
    val reminder = nextMeeting + date + "At Work" //Variable string
    println(reminder)
}*/

/*fun main() {
    println("Say \"hello\"")
} */

/*// BOOLEAN
fun main() {
    val notificationsEnabled: Boolean = false //Declare variable Boolean e inicializa en true
    println(notificationsEnabled)
}*/
/*fun main() {
    val notificationsEnabled: Boolean = false
    println("Are notifications enabled? " + notificationsEnabled)
}*/

/*
//DEFINIR UNA FUNCION Y LLAMARLA
fun main() {
    birthdayGreeting()
}
fun birthdayGreeting () {
    println("Happy Birthday, Rover!")
    println("You are now 5 years old!")
}
*/

/*fun main() {
    println(birthdayGreeting())
}
fun birthdayGreeting () : String {
    val nameGreeting = "Happy Birthday, Rover!"
    val ageGreeting = "You are now 5 years old!"
    return "$nameGreeting\n$ageGreeting"
}*/

/*
// AGREGAR PARAMETROS A UNA FUNCION
fun main() {
    println(birthdayGreeting("Rover"))
    println(birthdayGreeting("Rex "))
}
fun birthdayGreeting (name: String) : String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now 5 years old!"
    return "$nameGreeting\n$ageGreeting"
}
*/

/*//funciones con varios parametros
fun main() {
    println(birthdayGreeting("Rover", 5))
    println(birthdayGreeting("Rex ", 2))
}
fun birthdayGreeting (name: String, age: Int) : String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now $age years old!"
    return "$nameGreeting\n$ageGreeting"
}
*/

/*
// ARGUMENTOS CON NOMBRE

fun main() {
    println(birthdayGreeting ( age = 5, name = "Rover" ))
    println(birthdayGreeting("Rex ", 2))
}
fun birthdayGreeting (name: String, age: Int) : String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now $age years old!"
    return "$nameGreeting\n$ageGreeting"
}
*/

/*
// ARGUMENTOS PREDETERMINADOS
fun main() {
    println(birthdayGreeting ( age = 5 ))
    println(birthdayGreeting (age = 2 ))
}
fun birthdayGreeting (name: String = "Rover", age: Int) : String {
    return "Happy Birthday, $name! You are now $age years old!"
} */

/*
// IMPRIMIR MENSAJES EN DISTINTAS LINEAS
fun main () {
    println("Use the val keyword when the value doesn't change.")
    println("Use the var keyword when the value can change.")
    println("When you define a function, you define the parameters that can be passed to it.")
    println("When you call a function, you pass arguments for the parameters.")
} */

/*
//ENCONTRAR ERROR
fun main() {
    println("New chat message from a friend")
    // Los errores encontrado eran que terminaba con comilla simple y cerraba con una llave
}
*/

/*
fun main() {
    var discountPercentage: Int = 0 // Ahora es Variable y puede cambiar
    var offer: String = "" // Ahora es Variable y puede cambiar
    val item = "Google Chromecast" // Constante (no cambia)
    discountPercentage = 20 // Ya puede cambiar
    offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!"

    println(offer)
} */

/*
// CONCATENACION DE CADENAS
fun main() {
    val numberOfAdults = 20
    val numberOfKids = 30
    val total = numberOfAdults + numberOfKids // con el + muestra el mensaje de 30 y 20 ya que con "" se consideran strings
    println("The total party size is: $total: ")
    // se debian retirar las comillas para que contaran como int
}
*/

/*
fun main() {
    val baseSalary = 5000
    val bonusAmount = 1000
    val totalSalary = baseSalary + bonusAmount
    println("Congratulations for your bonus! You will receive a total of $totalSalary (additional bonus).")
    // El error corrregido es la hacer la suma correctamente, ya que las estaba tomando como un string
}
*/

/*
fun main() {
    val firstNumber = 10
    val secondNumber = 5
    val result = firstNumber + secondNumber
    println("$firstNumber + $secondNumber = $result")
    // El error es que la variable result no estaba declarada y no estaba la operacion matematica
}
*/

/*
fun main() {
    val firstNumber = 10
    val secondNumber = 5
    val thirdNumber = 8

    val result = add(firstNumber, secondNumber)
    val anotherResult = add(firstNumber, thirdNumber)

    println("$firstNumber + $secondNumber = $result")
    println("$firstNumber + $thirdNumber = $anotherResult")
}

// Define add() function below this line
fun add(num1: Int, num2: Int): Int {
    val sum = num1 + num2
    return sum
}

// la funcion add no existia, por lo tanto no encuentra la funcion que se intento usar.
*/


