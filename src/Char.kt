fun main(args: Array<String>) {
    var charA: Char = 'A'

    // Perbandingan dengan angka (komentar ini tidak akan jalan karena 65 adalah Int, bukan Char)
    // println(charA == 65) // Salah secara tipe data: Char != Int

    println("Apakah charA huruf kapital? " + charA.isUpperCase())
    println("Apakah charA huruf kecil? " + charA.isLowerCase())
    println("Apakah charA adalah angka? " + charA.isDigit())
    println("charA dalam huruf kecil: " + charA.lowercaseChar())

    val strA: String = charA.toString()
    println("Kini charA sudah menjadi String = $strA")
}
