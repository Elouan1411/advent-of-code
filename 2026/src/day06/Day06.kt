package day06

import utils.readInputListString

fun part1(input: List<String>): Int {
    val graph = createGraph(input)
    val corners = findCorner(graph)
    val distFromCorners = corners.map { corner -> bfs(graph, corner) }
    for (light in graph.keys) {
        val d = distFromCorners[0][light] ?: break
        // Find the node with the same distance to all 4 corners
        if (distFromCorners.all { it[light] == d }) return light.toInt()
    }
    return 0
}

fun bfs(graph: Map<String, Set<String>>, corner: String): Map<String, Int> {
    val distances = mutableMapOf(corner to 0)
    val f = Queue<String>()
    f.add(corner)

    while (!f.isEmpty()) {
        val current = f.pop() ?: break
        val currentDistance = distances.getValue(current)
        for (neighbor in graph[current].orEmpty()) {
            if (neighbor !in distances) {
                distances[neighbor] = currentDistance + 1
                f.add(neighbor)
            }
        }
    }

    return distances
}

fun createGraph(input: List<String>): Map<String, Set<String>> {
    val maps = mutableMapOf<String, MutableSet<String>>()
    for (line in input) {
        val light = line.substringBefore('-')
        val neighbors = line.substringAfter('-').split(',')
        maps.getOrPut(light) { mutableSetOf() }.addAll(neighbors)
        for (neighbor in neighbors) {
            maps.getOrPut(neighbor) { mutableSetOf() }.add(light)
        }
    }
    return maps
}

fun findCorner(graph: Map<String, Set<String>>): List<String> {
    return graph.filterValues { it.size == 2 }.keys.toList()
}

fun getLightAtPosition(allPosition: Map<String, Position>, position: Position): String? {
    return allPosition.entries.firstOrNull { it.value == position }?.key
}

fun generateCoordinatesOfGraphe(graph: Map<String, Set<String>>): Map<String, Position>? {
    val corners = findCorner(graph)
    val allPositions = mutableMapOf<String, Position>()

    // 1. Starting corner
    val firstCorner = corners.first()
    allPositions[firstCorner] = Position(0, 0)

    // 2. First neighbor
    var current = graph[corners[0]]?.first() ?: return null
    allPositions[current] = Position(1, 0)

    var neighbors = graph[current] ?: return null

    // 3. Move along the row until we reach the opposite corner (2 neighbors)
    while (neighbors.size > 2) {
        // The next node must be on the border (at most 3 neighbors) and not placed yet
        val next = neighbors.firstOrNull { neighbor ->
            neighbor !in allPositions && (graph[neighbor]?.size ?: 4) <= 3
        } ?: return null

        val positionOfCurrent = allPositions[current] ?: return null
        allPositions[next] = Position(positionOfCurrent.x + 1, positionOfCurrent.y)

        // Update current and its neighbors for the next step
        current = next
        neighbors = graph[current] ?: return null
    }

    val sizeOfSquare = allPositions.size

    for (y in 1 until sizeOfSquare) {
        for (x in 0 until sizeOfSquare) {
            // Get the light right above
            val lightAbove = getLightAtPosition(allPositions, Position(x, y - 1)) ?: return null
            // Its only neighbor not placed yet must be right below it
            val next = graph[lightAbove]?.firstOrNull { neighbor -> neighbor !in allPositions } ?: return null
            allPositions[next] = Position(x, y)
        }
    }
    return allPositions
}

fun part2(
    input: List<String>,
    knownPositions: Map<String, Position>,
    goal: String,
): Position? {
    val graph = createGraph(input)
    val allPositions = generateCoordinatesOfGraphe(graph) ?: return null
    val goodTransformation = findGoodTransformation(allPositions, knownPositions) ?: return null

    val posOfGoal = allPositions[goal] ?: return null
    return goodTransformation(posOfGoal)
}

fun findGoodTransformation(
    allPositions: Map<String, Position>,
    knownPositions: Map<String, Position>
): ((Position) -> Position)? {
    val transforms: List<(Position) -> Position> = listOf(
        { p -> Position(p.x, p.y) },
        { p -> Position(-p.y, p.x) },
        { p -> Position(-p.x, -p.y) },
        { p -> Position(p.y, -p.x) },
        { p -> Position(-p.x, p.y) },
        { p -> Position(p.y, p.x) },
        { p -> Position(p.x, -p.y) },
        { p -> Position(-p.y, -p.x) }
    )

    val firstKnown = knownPositions.entries.firstOrNull() ?: return null
    val p1 = allPositions[firstKnown.key] ?: return null

    for (transform in transforms) {
        val t1 = transform(p1)
        val gap = Position(firstKnown.value.x - t1.x, firstKnown.value.y - t1.y)

        if (knownPositions.all { (name, target) ->
                val p = allPositions[name] ?: return null
                val t = transform(p)
                Position(t.x + gap.x, t.y + gap.y) == target
            }
        ) {
            return { p ->
                val t = transform(p)
                Position(t.x + gap.x, t.y + gap.y)
            }
        }
    }
    return null
}

fun main() {
    val input = readInputListString("src/day06/inputs/input.txt")
    println("Part 1: ${part1(input)}")
    val knownPositions = mapOf(
        "1" to Position(47, 30),
        "2" to Position(29, 59),
        "3" to Position(56, 35),
    )
    println("Part 2: ${part2(input, knownPositions, "2026")}")
}
