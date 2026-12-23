fun getSecondSmallest(numbers: IntArray): Int {

    var smallest = numbers[0]
    for (n in numbers) {
        if (n < smallest) {
            smallest = n
        }
    }

    var second = smallest
    for (n in numbers) {
        if (n > smallest && (second == smallest || n < second)) {
            second = n
        }
    }

    return second
}

