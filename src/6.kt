fun analyzeScores(scores: IntArray) {
    var sum = 0

    for (i in scores) {
        sum += i
    }

    var average = sum / scores.size
    var above = 0
    var below = 0

    for (i in scores) {
        if (i >= average) {
            above++
        } else {
            below++
        }
    }

}