def first(data: str) -> int:
    result = 0

    patterns = ["r", "o", "y", "g", "b", "v"]
    cursor = 0

    for instruction in data:
        if instruction not in patterns:
            continue

        steps = 1
        cursor += 1
        cursor %= len(patterns)

        while patterns[cursor] != instruction:
            steps += 1
            cursor += 1
            cursor %= len(patterns)

        result += steps

    return result


def second(data: str) -> int:
    result = 0

    patterns = ["r", "o", "y", "g", "b", "v"]
    optimal = ["r", "v", "b", "g", "y", "o"]
    frequency: dict = {n: 0 for n in optimal}

    for instruction in data:
        if instruction not in patterns:
            continue

        frequency[instruction] += 1

    program = "".join(c * count for c, count in frequency.items())

    cursor = 0
    for instruction in program:
        steps = 1
        cursor += 1
        cursor %= len(patterns)

        while patterns[cursor] != instruction:
            steps += 1
            cursor += 1
            cursor %= len(patterns)

        result += steps

    return result
