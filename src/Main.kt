// CLASSES (Necessárias para os exercícios 19 e 20)

// Exercício 19: Classe ContaBancaria
class ContaBancaria(val nomeTitular: String, saldoInicial: Double = 0.0) {
    // O atributo saldo é privado, conforme solicitado
    private var saldo: Double = saldoInicial

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Depósito de R$ $valor realizado com sucesso.")
        } else {
            println("Valor de depósito inválido.")
        }
    }

    fun sacar(valor: Double) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
            println("Saque de R$ $valor realizado com sucesso.")
        } else {
            println("Saldo insuficiente ou valor inválido para saque.")
        }
    }

    fun consultarSaldo(): Double {
        return saldo
    }
}

// Exercício 20: Classes Funcionario e Gerente
open class Funcionario(val nome: String, val salario: Double) {
    open fun calcularSalario(): Double {
        return salario
    }
}

class Gerente(nome: String, salario: Double) : Funcionario(nome, salario) {
    // Sobrescrevendo o método para adicionar 20% de comissão
    override fun calcularSalario(): Double {
        return salario * 1.20
    }
}

// ==========================================
// FUNÇÃO PRINCIPAL (MAIN)
// ==========================================
fun main() {
    println("========== LISTA 1 - PARTE 1 ==========\n")

    // ---------------------------------------------------------
    // Exercício 1: Par ou Ímpar
    // ---------------------------------------------------------
    println("--- Exercício 1: Par ou Ímpar ---")
    val num1 = 7
    if (num1 % 2 == 0) {
        println("O número $num1 é Par.")
    } else {
        println("O número $num1 é Ímpar.")
    }

    // ---------------------------------------------------------
    // Exercício 2: Positivo, Negativo ou Zero
    // ---------------------------------------------------------
    println("\n--- Exercício 2: Positivo, Negativo ou Zero ---")
    val num2 = -5
    if (num2 > 0) {
        println("O número $num2 é Positivo.")
    } else if (num2 < 0) {
        println("O número $num2 é Negativo.")
    } else {
        println("O número é Zero.")
    }

    // ---------------------------------------------------------
    // Exercício 3: Classificação por Idade
    // ---------------------------------------------------------
    println("\n--- Exercício 3: Classificação por Idade ---")
    val idade = 25
    when {
        idade < 12 -> println("Criança")
        idade in 12..17 -> println("Adolescente")
        idade in 18..59 -> println("Adulto")
        else -> println("Idoso")
    }

    // ---------------------------------------------------------
    // Exercício 4: Tabuada de 1 a 10
    // ---------------------------------------------------------
    println("\n--- Exercício 4: Tabuada ---")
    val numTabuada = 5
    for (i in 1..10) {
        println("$numTabuada x $i = ${numTabuada * i}")
    }

    // ---------------------------------------------------------
    // Exercício 5: Soma de um Array
    // ---------------------------------------------------------
    println("\n--- Exercício 5: Soma de Array ---")
    val arraySoma = arrayOf(1, 2, 3, 4)
    var somaTotal = 0
    for (num in arraySoma) {
        somaTotal += num
    }
    println("A soma do array é: $somaTotal")

    // ---------------------------------------------------------
    // Exercício 6: Maior número do Array
    // ---------------------------------------------------------
    println("\n--- Exercício 6: Maior número do Array ---")
    val arrayMaior = arrayOf(5, 8, 2, 10, 3)
    var maior = arrayMaior[0]
    for (num in arrayMaior) {
        if (num > maior) maior = num
    }
    println("O maior número é: $maior")

    // ---------------------------------------------------------
    // Exercício 7: Contagem Regressiva
    // ---------------------------------------------------------
    println("\n--- Exercício 7: Contagem Regressiva ---")
    var contador = 5
    while (contador >= 0) {
        print("$contador ")
        contador--
    }
    println() // Pular linha

    // ---------------------------------------------------------
    // Exercício 8: Soma apenas dos Pares
    // ---------------------------------------------------------
    println("\n--- Exercício 8: Soma dos Pares ---")
    val arrayPares = arrayOf(1, 2, 3, 4)
    var somaPares = 0
    for (num in arrayPares) {
        if (num % 2 == 0) somaPares += num
    }
    println("A soma dos números pares é: $somaPares")

    // ---------------------------------------------------------
    // Exercício 9: Função Dobro
    // ---------------------------------------------------------
    println("\n--- Exercício 9: Função Dobro ---")
    fun dobro(numero: Int): Int {
        return numero * 2
    }
    println("O dobro de 10 é: ${dobro(10)}")

    // ---------------------------------------------------------
    // Exercício 10: Média de 3 notas
    // ---------------------------------------------------------
    println("\n--- Exercício 10: Média de 3 notas ---")
    fun calcularMedia(n1: Double, n2: Double, n3: Double): Double {
        return (n1 + n2 + n3) / 3
    }
    println("A média das notas é: ${calcularMedia(7.0, 8.5, 9.0)}")

    // ---------------------------------------------------------
    // Exercício 11: Celsius para Fahrenheit
    // ---------------------------------------------------------
    println("\n--- Exercício 11: Celsius para Fahrenheit ---")
    fun celsiusParaFahrenheit(c: Double): Double {
        return (c * 1.8) + 32
    }
    println("25°C em Fahrenheit é: ${celsiusParaFahrenheit(25.0)}")


    println("\n========== LISTA 1 - PARTE 2 ==========\n")

    // ---------------------------------------------------------
    // Exercício 12: Batata Quente (1 a 100)
    // ---------------------------------------------------------
    println("--- Exercício 12: Batata Quente ---")
    for (i in 1..100) {
        if (i % 3 == 0 && i % 5 == 0) {
            println("BatataQuente")
        } else if (i % 3 == 0) {
            println("Batata")
        } else if (i % 5 == 0) {
            println("Quente")
        } else {
            println(i)
        }
    }

    // ---------------------------------------------------------
    // Exercício 13: Nova lista apenas com ímpares
    // ---------------------------------------------------------
    println("\n--- Exercício 13: Lista de Ímpares ---")
    val listaOriginal = listOf(1, 2, 3, 4, 5, 6, 7)
    val listaImpares = mutableListOf<Int>()
    for (num in listaOriginal) {
        if (num % 2 != 0) {
            listaImpares.add(num)
        }
    }
    println("Lista original: $listaOriginal")
    println("Lista de ímpares: $listaImpares")

    // ---------------------------------------------------------
    // Exercício 14: Total da compra
    // ---------------------------------------------------------
    println("\n--- Exercício 14: Total da Compra ---")
    val precos = listOf(10.50, 20.0, 5.99)
    var totalCompra = 0.0
    for (preco in precos) {
        totalCompra += preco
    }
    println("O total da compra é: R$ $totalCompra")

    // ---------------------------------------------------------
    // Exercício 15: Média de idades (maiores de idade)
    // ---------------------------------------------------------
    println("\n--- Exercício 15: Média de Maiores de Idade ---")
    val idades = listOf(15, 20, 25, 17, 30)
    var somaMaiores = 0
    var countMaiores = 0
    for (idade in idades) {
        if (idade >= 18) {
            somaMaiores += idade
            countMaiores++
        }
    }
    if (countMaiores > 0) {
        println("A média de idade dos maiores de idade é: ${somaMaiores.toDouble() / countMaiores}")
    } else {
        println("Não há maiores de idade na lista.")
    }

    // ---------------------------------------------------------
    // Exercício 16: Fatorial
    // ---------------------------------------------------------
    println("\n--- Exercício 16: Fatorial ---")
    val numFatorial = 5
    var resultadoFatorial = 1L // Usando Long para evitar overflow em números maiores
    for (i in 1..numFatorial) {
        resultadoFatorial *= i
    }
    println("O fatorial de $numFatorial é: $resultadoFatorial")

    // ---------------------------------------------------------
    // Exercício 17: Objeto Pessoa e Método
    // ---------------------------------------------------------
    println("\n--- Exercício 17: Objeto Pessoa ---")
    // Para garantir que o método exiba a frase exata, usamos uma classe local ou um data class com método
    class Pessoa(val nome: String, val idade: Int, val cidade: String) {
        fun apresentar() {
            println("$nome tem $idade anos e mora em $cidade.")
        }
    }
    val pessoa1 = Pessoa("Maria", 25, "São Paulo")
    pessoa1.apresentar()

    // ---------------------------------------------------------
    // Exercício 18: Produto mais caro
    // ---------------------------------------------------------
    println("\n--- Exercício 18: Produto mais caro ---")
    data class Produto(val nome: String, val preco: Double)
    val produtos = listOf(
        Produto("Teclado", 150.0),
        Produto("Monitor", 900.0),
        Produto("Mouse", 80.0)
    )
    var produtoMaisCaro = produtos[0]
    for (p in produtos) {
        if (p.preco > produtoMaisCaro.preco) {
            produtoMaisCaro = p
        }
    }
    println("O produto mais caro é: ${produtoMaisCaro.nome}")

    // ---------------------------------------------------------
    // Exercício 19: ContaBancaria
    // ---------------------------------------------------------
    println("\n--- Exercício 19: Conta Bancária ---")
    val minhaConta = ContaBancaria("João", 100.0)
    println("Saldo inicial: R$ ${minhaConta.consultarSaldo()}")
    minhaConta.depositar(50.0)
    minhaConta.sacar(30.0)
    println("Saldo final: R$ ${minhaConta.consultarSaldo()}")

    // ---------------------------------------------------------
    // Exercício 20: Herança Funcionario/Gerente
    // ---------------------------------------------------------
    println("\n--- Exercício 20: Funcionário e Gerente ---")
    val funcionarioComum = Funcionario("Carlos", 3000.0)
    val gerente = Gerente("Ana", 5000.0)

    println("Salário do Funcionário ${funcionarioComum.nome}: R$ ${funcionarioComum.calcularSalario()}")
    println("Salário do Gerente ${gerente.nome} (com 20% de comissão): R$ ${gerente.calcularSalario()}")
}