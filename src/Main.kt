fun main(){
    val pessoa1 = Pessoa("Carlos", 30)
    val pessoa2 = Pessoa("André", 34)

    println("Nome da pessoa 01: ${pessoa1.nome}")
    pessoa1.apresentar()

    println("Idade da pessoa 02: ${pessoa2.idade}")
    pessoa2.apresentar()

    val produto1 = Produto("Notebook", 3500.55)
    val produto2 = Produto("tablet", 1500.3)
    val produto3 = Produto("celular", 900.0)

    println("Produto 01 = $produto1")
    println("Produto 1 é igual ao produto 3? ${produto1 == produto3}")

}
class Pessoa(val nome: String, var idade: Int){
    fun apresentar(){
        println("Olá meu nome é $nome, e eu tenho $idade anos!")
    }

}

data class Produto(val nome: String, val preco: Double){

}