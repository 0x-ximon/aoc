public class Lib
{
    public static int First(string[] data)
    {
        int result = 0;

        var graph = new Dictionary<int, HashSet<int>>();
        var distances = new Dictionary<int, List<int>>();
        var degrees = new Dictionary<int, int>();
        var corners = new List<int>();

        foreach (var line in data)
        {
            var chunks = line.Split("-");
            var node = int.Parse(chunks[0]);

            var edges = chunks[1].Split(",");
            foreach (var edge in edges)
            {
                var next = int.Parse(edge);

                {
                    if (!graph.TryGetValue(node, out var current))
                        current = [];

                    if (!degrees.TryGetValue(node, out var degree))
                        degree = 0;

                    current.Add(next);
                    graph[node] = current;
                    degrees[node] = degree + 1;
                }
                {
                    if (!graph.TryGetValue(next, out var current))
                        current = [];

                    if (!degrees.TryGetValue(next, out var degree))
                        degree = 0;

                    current.Add(node);
                    graph[next] = current;
                    degrees[next] = degree + 1;
                }
            }
        }

        foreach (var (node, degree) in degrees)
            if (degree == 2)
                corners.Add(node);

        foreach (var corner in corners)
        {
            var visited = new HashSet<int>();
            var queue = new Queue<(int, int)>();
            queue.Enqueue((corner, 0));
            visited.Add(corner);

            while (queue.Count != 0)
            {
                var (node, distance) = queue.Dequeue();
                if (!distances.TryGetValue(node, out var current))
                    current = [];

                current.Add(distance);
                distances[node] = current;

                foreach (var next in graph[node])
                {
                    if (visited.Contains(next))
                        continue;

                    queue.Enqueue((next, distance + 1));
                    visited.Add(next);
                }
            }
        }

        foreach (var (node, distance) in distances)
            if (distance.Distinct().Count() == 1)
                result = node;

        return result;
    }

    public static int Second(string[] data)
    {
        return 0;
    }
}
