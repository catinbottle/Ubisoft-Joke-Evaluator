// import ubislop
// import terrible.corporate.humor

fun main() {
    println("Ubisoft joke offensiveness evaluator©®™")
    println("V1.0, super duper proprietary no sharing closed source")
    println("pls input joke")

    val flaggedWords = listOf(
        "funny", "soul", "funniness", "open-source", "contributing to any project",
        "free", "no freemium", "being original", "tax", "evasion", "arson",
        "divorce", "crippling", "unemployment", "hemorrhoids", "lobotomy",
        "federal", "guillotine", "schizophrenia", "liver", "failure",
        "bitch", "bastard", "motherfucker", "dick", "asshole", "shit", "crap"
    )

    val joke = readln()
    val hasFlaggedWord = flaggedWords.any { word -> jokeContainsWord(joke, word) }

    if (hasFlaggedWord) {
        println("this is not a good joke. we'll lose all our shareholders and investors, are you cuckoo?!")
    } else {
        println("good joke, you shall move up the corporate ladder with 500 more of these!")
    }
}

fun jokeContainsWord(joke: String, word: String): Boolean {
    if (word.isEmpty()) return false
    return joke.contains(other = word, ignoreCase = true)
}
