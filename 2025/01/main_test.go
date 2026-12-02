package main

import (
	"testing"
)

var data = []string{
	"L68",
	"L30",
	"R48",
	"L5",
	"R60",
	"L55",
	"L1",
	"L99",
	"R14",
	"L82",
}

func Test_First(t *testing.T) {
	firstExpected := int64(3)
	firstActual := first(data)
	if firstExpected != firstActual {
		t.Errorf("expected: %d, actual: %d", firstExpected, firstActual)
	}
}

func Test_Second(t *testing.T) {
	secondExpected := int64(6)
	secondActual := second(data)
	if secondExpected != secondActual {
		t.Errorf("expected: %d, actual: %d", secondExpected, secondActual)
	}
}
