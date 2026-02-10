fun main() {
    println("Ejercicios de when")
    ejercicio1(5)
    ejercicio2(7)
    ejercicio3("Azul")
    ejercicio4("root")
    println("Ejercicios de for")
    ejercicio5()
    ejercicios6()
    ejercicios7()
    ejercicios8()

}
//ejercicios de when
fun ejercicio1(dia: Int){
    when (dia){
        1 -> println("lunes")
        2 -> println("Martes")
        3 -> println("Miercoles")
        else -> println("Dia invalido")
    }
}
fun ejercicio2(calificacion: Int){
    when (calificacion){
        10 -> println("Excelente")
        9 -> println("Muy bien")
        8 -> println("Bien")
        else -> println("Reprovado")
    }
}
fun ejercicio3(semaforo: String){
    when(semaforo){
        "Rojo" -> println("Alto")
        "Amarilla" -> println("Precaucion")
        "Verde" -> println("Avance")
        else -> println("Color Invalido")
    }
}
fun ejercicio4(rol: String){
    when(rol){
        "admin" -> println("Acceso Total")
        "user" -> println("Acceso Limitado")
        "invitado" -> println("Solo Lectura")
        else -> println("Rol desconocido")
    }
}
//ejercicios de for
fun ejercicio5(){
    for (i in 1..5){
        println(i)
    }
}
fun ejercicios6(){
    for (i in 1..3){
        println("Hola kotlin")
    }
}
fun ejercicios7(){
    val nombres = arrayOf("Ana", "Luis", "Carlos")
    /* Forma simple (el mas fino)
    for (nombre in nombres){
        println(nombre)
    }*/
    for (i in nombres.indices){
        println(nombres[i])
    }
}
fun ejercicios8(){
    val numeros = arrayOf(10, 20, 30)
    //Usamos numero.size para contar el tamaño del arreglo, asi lo usamos como un
    // rango exclusivo del tamaño del arreglo
    for (i in 0 until numeros.size) {
        println("Índice $i")
    }
}