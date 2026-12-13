data class Point(val x: Int, val y: Int)

data class Rect(val a: Point, val b: Point, val c: Point, val d: Point)

fun first(data: List<String>): Int {
    var result = 0
    var points = HashSet<Point>()
    var visited = HashSet<Rect>()

    for (i in data.indices) {
        var line = data[i]

        for (j in line.indices) {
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
    var points = HashSet<Point>()
    var visited = HashSet<Rect>()

    for (i in data.indices) {
        var line = data[i]

        for (j in line.indices) {
            if (data[i][j] == '#') points.add(Point(x = i, y = j))
        }
    }

    for ((i, p) in points.withIndex()) {
        for ((j, q) in points.withIndex()) {
            if (i < j) continue
            if (p == q) continue

            // Visualize it as tilted
            // b ----- c
            // | ----- |
            // | --m-- |
            // | ----- |
            // a ----- d

            // A => (4, 2)
            // C => (9, 5)
            // M => (A + C) / 2 => (6.5, 3.5)
            //
            // u => M - C => (2.5, 1.5)
            // v => (-u.y, u.x) => (-1.5, 2.5)
            // w => (u.y, -u.x) => (1.5, -2.5)
            //
            // B => M + v => (5, 6)
            // D => M + w => (8, 1)
            //
            // Using dx, dy, sx and sy
            // dx => A.x - C.x => -5
            // dy => A.y - C.y => -3
            // sx => A.x + C.x => 13
            // sy => A.y + C.y => 7
            //
            // B => ((sx - dy) / 2, (sy + dx) / 2) => (8, 1)
            // D => ((sx + dy) / 2, (sy - dx) / 2) => (5, 6)

            var dx = q.x - p.x
            var dy = q.y - p.y
            if ((dx + dy) % 2 != 0) continue

            var sx = p.x + q.x
            var sy = p.y + q.y

            var a = p
            var b = Point((sx - dy) / 2, (sy + dx) / 2)
            var c = q
            var d = Point((sx + dy) / 2, (sy - dx) / 2)

            var vs = listOf(a, b, c, d).sortedWith(compareBy({ it.x }, { it.y }))
            var r = Rect(vs[0], vs[1], vs[2], vs[3])
            if (visited.contains(r)) continue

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
