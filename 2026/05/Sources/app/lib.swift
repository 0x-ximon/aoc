import Foundation

typealias Button = String
typealias Operand = Int

enum Operation {
    case Append
    case Multiply
    case Divide
    case Replace
    case Octal
    case Backspace
}

struct lib {
    static func first(data: [String]) -> Int {
        var result = 0

        let tokens = data[0].split(separator: " ").map(String.init)
        let operations = tokens.map(tokenizer)

        let possibilities = traverse(operations: operations, state: 0, depth: 0)
        result = possibilities.reduce(0) { total, value in total + value }

        return result
    }

    static func second(data: [String]) -> Int {
        let result = 0
        return result
    }
}

func tokenizer(input: String) -> (Operation, [Operand]) {
    var result: (Operation, [Operand])

    if input == "[bksp]" {
        result.0 = Operation.Backspace
        result.1 = []
        return result
    }

    if input == "[oct]" {
        result.0 = Operation.Octal
        result.1 = []
        return result
    }

    if input.contains("*") {
        let index = input.index(input.startIndex, offsetBy: 2)
        let op = input[index]

        if let op = op.wholeNumberValue {
            result.0 = Operation.Multiply
            result.1 = [op]
            return result
        } else {
            fatalError("Could not convert: \(op)")
        }
    }

    if input.contains("/") {
        let index = input.index(input.startIndex, offsetBy: 2)
        let op = input[index]

        if let op = op.wholeNumberValue {
            result.0 = Operation.Divide
            result.1 = [op]
            return result
        } else {
            fatalError("Could not convert: \(op)")
        }
    }

    if input.contains("->") {
        result.0 = Operation.Replace
        result.1 = []

        var index = input.index(input.startIndex, offsetBy: 1)
        var op = input[index]

        if let op = op.wholeNumberValue {
            result.1.append(op)
        } else {
            fatalError("Could not convert: \(op)")
        }

        index = input.index(input.startIndex, offsetBy: 4)
        op = input[index]

        if let op = op.wholeNumberValue {
            result.1.append(op)
        } else {
            fatalError("Could not convert: \(op)")
        }

        return result
    }

    let index = input.index(input.startIndex, offsetBy: 1)
    let op = input[index]

    if let op = op.wholeNumberValue {
        result.0 = Operation.Append
        result.1 = [op]
        return result
    } else {
        fatalError("Could not convert: \(op)")
    }

}

func traverse(operations: [(Operation, [Operand])], state: Int, depth: Int) -> Set<Int> {
    if depth > 3 { return [] }

    var possibilities = Set<Int>.init()
    possibilities.insert(state)

    for (operation, operands) in operations {
        let state = transitioner(state: state, operation: operation, operands: operands)
        let traversed = traverse(operations: operations, state: state, depth: depth + 1)
        for t in traversed { possibilities.insert(t) }
    }

    return possibilities
}

func transitioner(state: Int, operation: Operation, operands: [Operand]) -> Int {
    switch operation {
    case Operation.Append:
        let op = operands[0]
        return appender(input: op)

    case Operation.Multiply:
        let op = operands[0]
        return multiplier(input: op)

    case Operation.Divide:
        let op = operands[0]
        return divider(input: op)

    case Operation.Replace:
        let a = operands[0]
        let b = operands[1]
        return replacer(a: a, b: b)

    case Operation.Octal:
        return octaler()

    case Operation.Backspace:
        return backspacer()
    }

    func appender(input: Int) -> Int {
        if state == 0 { return input }

        let digits = String(input).count
        let output = state * Int(pow(10.0, Double(digits))) + input

        return output
    }

    func multiplier(input: Int) -> Int {
        let output = state * input
        return output
    }

    func divider(input: Int) -> Int {
        let output = state / input
        return output
    }

    func replacer(a: Int, b: Int) -> Int {
        let replaced = String(state).replacing(String(a), with: String(b))

        if let output = Int(replaced) {
            return output
        } else {
            fatalError("Could not convert: \(replaced)")
        }
    }

    func octaler() -> Int {
        let stringified = String(state, radix: 8)

        if let output = Int(stringified) {
            return output
        } else {
            fatalError("Could not convert: \(stringified)")
        }
    }

    func backspacer() -> Int {
        if state < 10 { return 0 }

        var stringified = String(state)
        stringified.removeLast()

        if let output = Int(stringified) {
            return output
        } else {
            fatalError("Could not convert: \(stringified)")
        }
    }

}
