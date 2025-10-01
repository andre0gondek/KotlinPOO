fun main(){
    val pessoa1 = Pessoa("Carlos", 30)
    val pessoa2 = Pessoa("André", 34)

    println("Nome da pessoa 01: ${pessoa1.nome}")
    pessoa1.apresentar()

    println("Idade da pessoa 02: ${pessoa2.idade}")
    pessoa2.apresentar()

}
class Pessoa(val nome: String, var idade: Int){
    fun apresentar(){
        println("Olá meu nome é $nome, e eu tenho $idade anos!")
    }
}