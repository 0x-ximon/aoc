from lib import first, second

data = "obbvb"


def test_first():
    first_expected = 16
    first_actual = first(data)
    assert first_expected == first_actual


def test_second():
    second_expected = 0
    second_actual = second(data)
    assert second_expected == second_actual
