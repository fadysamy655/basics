fun assignGrades(scores: IntArray) {

    var best = 0
    for (score in scores) {
        if (score > best) {
            best = score
        }
    }
    for (score in scores) {
        if (score >= best - 10) {
            println("$score : A")
        } else if (score >= best - 20) {
            println("$score : B")
        } else if (score >= best - 30) {
            println("$score : C")
        } else if (score >= best - 40) {
            println("$score : D")
        } else {
            println("$score : F")
        }
    }
}
