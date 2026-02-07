
// Fonction qui calcule les points gagnés
fun getPoints(
    basePoints: Int,
    boost: Int,
    bonusMultiplier: Int
): Int {

    // Vérification du boost
    if (boost <= 0) {
        println("Aucun boost actif → 0 point")
        return 0
    }

    // Calcul des points
    val total = basePoints * boost * bonusMultiplier
    println("Calcul : $basePoints × $boost × $bonusMultiplier = $total")

    // Empêcher un score négatif
    return if (total > 0) total else 0
}

fun main() {
    var score = 0
    var coups = 0

    println("Score initial : $score")

    coups++
    score += getPoints(10, 1, 1)
    println("Après action $coups → Score : $score\n")

    coups++
    score += getPoints(20, 2, 2)
    println("Après action $coups → Score : $score\n")

    coups++
    score += getPoints(-10, 1, 1)
    println("Après action $coups → Score : $score\n")

    println("Score final : $score")
    println("Nombre total de coups : $coups")
}
