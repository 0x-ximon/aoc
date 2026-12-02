from lib import first, second


def test_first():
    data = "obbvb"
    first_expected = 16
    first_actual = first(data)
    assert first_expected == first_actual


def test_second():
    data = "rybryb"
    second_expected = 32
    second_actual = second(data)
    assert second_expected == second_actual
