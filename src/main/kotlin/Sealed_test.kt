sealed class Mammal(val name: String)

class Cat(val catName: String) : Mammal(catName)
class Dog(val dogName: String, val eat: String) : Mammal(dogName)

fun getMammalMessage(mammal: Mammal): Unit =
    when (mammal) {
        is Cat -> println("안녕 고양이야. 너의 이름은 ${mammal.name} 이구나")
        is Dog -> println("안녕 ${mammal.name}야!! ${mammal.eat}을 먹고 있구나")
    }

fun main() {
    val cucu = Cat(catName = "Cucu")
    val dog = Dog(dogName = "Dog", eat = "한우")

    getMammalMessage(cucu)
    getMammalMessage(dog)
}
