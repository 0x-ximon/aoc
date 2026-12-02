package main

import (
	"fmt"
	"log"
	"maps"
	"slices"
	"strconv"
)

func first(data []string) int64 {
	var result int64

	m := map[string]int{}
	for _, id := range data {
		m[id]++
	}

	top := slices.SortedFunc(maps.Keys(m), func(a, b string) int {
		return m[b] - m[a]
	})

	a, err := strconv.ParseInt(top[0], 10, 64)
	if err != nil {
		log.Fatalln(fmt.Errorf("number conversion failed => %w", err))
	}

	b, err := strconv.ParseInt(top[1], 10, 64)
	if err != nil {
		log.Fatalln(fmt.Errorf("number conversion failed => %w", err))
	}

	c, err := strconv.ParseInt(top[2], 10, 64)
	if err != nil {
		log.Fatalln(fmt.Errorf("number conversion failed => %w", err))
	}

	result = a * b * c
	return result
}

func second(data []string) int64 { return 0 }
