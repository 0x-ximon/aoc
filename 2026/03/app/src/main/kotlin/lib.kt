data class Point(val x: Int, val y: Int)

data class Rect(val a: Point, val b: Point, val c: Point, val d: Point)

fun first(data: List<String>): Int {
    var result = 0
    var points = HashSet<Point>()
    var visited = HashSet<Rect>()

    for (i in 0..<data.size) {
        var line = data[i]

        for (j in 0..<line.length) {
            if (data[i][j] == '#') points.add(Point(x = i, y = j))
        }
    }

    // A Heuritic that solves what I want since c and d were derived from a and b so
    // no need for me to care about diagonals
    fun isSquare(rect: Rect): Boolean {
        // if d.x - a.x != a.y - c.y return false
        if (rect.d.x - rect.a.x != rect.a.y - rect.c.y) return false

        // if d.y - b.y != b.x - c.x return false
        if (rect.d.y - rect.b.y != rect.b.x - rect.c.x) return false

        return true
    }

    for ((i, p) in points.withIndex()) {
        for ((j, q) in points.withIndex()) {
            if (i < j) continue
            if (p.x == q.x || p.y == q.y) continue

            // a --- d
            // | --- |
            // | --- |
            // c --- b

            var a = Point(minOf(p.x, q.x), maxOf(p.y, q.y))
            var b = Point(maxOf(p.x, q.x), minOf(p.y, q.y))
            var c = Point(minOf(p.x, q.x), minOf(p.y, q.y))
            var d = Point(maxOf(p.x, q.x), maxOf(p.y, q.y))

            val r = Rect(a, b, c, d)
            if (visited.contains(r)) continue
            if (!isSquare(r)) continue

            // Verify each point is in the grid.
            if (!points.contains(a)) continue
            if (!points.contains(b)) continue
            if (!points.contains(c)) continue
            if (!points.contains(d)) continue

            visited.add(r)
            result++
        }
    }

    return result
}

fun second(data: List<String>): Int {
    var result = 0
    return result
}
