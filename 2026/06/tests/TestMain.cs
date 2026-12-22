namespace tests;

[TestClass]
public sealed class TestMain
{
    readonly string[] data = ["7-8", "6-9,8", "1-4,6", "5-7,6,2", "9-2,4", "3-1", "8-3"];

    [TestMethod]
    public void TestFirst()
    {
        int firstExpected = 6;
        int firstActual = Lib.First(data);
        Assert.AreEqual(firstExpected, firstActual);
    }

    [TestMethod]
    public void TestSecond()
    {
        int secondExpected = 0;
        int secondActual = Lib.Second(data);
        Assert.AreEqual(secondExpected, secondActual);
    }
}
