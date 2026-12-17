import Testing

@testable import app

let data: [String] = ["[9] [*9] [/2] [1->9] [oct] [bksp]"]

@Test
func testFirst() throws {
    let firstExpected = 4268
    let firstActual = app.lib.first(data: data)
    #expect(firstExpected == firstActual)
}

@Test
func testSecond() throws {
    let secondExpected = 35_332_647
    let secondActual = app.lib.second(data: data)
    #expect(secondExpected == secondActual)
}
