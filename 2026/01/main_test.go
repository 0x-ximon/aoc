package main

import "testing"

var data = []string{
	"57",
	"57",
	"55",
	"57",
	"76",
	"78",
	"57",
	"45",
	"43",
	"78",
	"43",
	"76",
	"43",
	"78",
	"57",
	"45",
	"57",
	"76",
	"43",
	"43",
	"76",
}

func Test_First(t *testing.T) {
	firstExpected := int64(186276)
	firstActual := first(data)
	if firstExpected != firstActual {
		t.Errorf("expected: %d, actual: %d", firstExpected, firstActual)
	}
}

func Test_Second(t *testing.T) {
	secondExpected := int64(193050)
	secondActual := second(data)
	if secondExpected != secondActual {
		t.Errorf("expected: %d, actual: %d", secondExpected, secondActual)
	}
}
