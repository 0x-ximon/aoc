package ximon;

import java.util.HashSet;
import java.util.List;

public class Lib {
    public static int first(final List<String> data) {
        var result = 0;

        outer:
        for (final var line : data) {
            var codes = new HashSet<Character>();
            for (var i = 0; i < line.length(); i++) {
                var token = line.charAt(i);
                if (token != '?') codes.add(token);
            }

            var instructions = 1;
            if (codes.size() <= 1) {
                result += instructions;
                continue;
            }

            inner:
            for (var n = codes.size(); n <= line.length(); n++) {
                var target = new Character[n];
                for (var i = 0; i < target.length; i++) target[i] = '?';

                for (var i = 0; i < line.length(); i++) {
                    var token = line.charAt(i);
                    if (token == '?') continue;

                    var j = i % n;
                    var stored = target[j];

                    if (stored != '?' && stored != token) continue inner;
                    else target[j] = token;
                }

                instructions = n;
                result += instructions;
                continue outer;
            }
        }

        return result;
    }

    public static int second(final List<String> data) {
        var result = 0;

        var barcode = new String();
        for (var line : data) barcode += line.trim();

        var codes = new HashSet<Character>();
        for (var i = 0; i < barcode.length(); i++) {
            var token = barcode.charAt(i);
            if (token != '?') codes.add(token);
        }

        inner:
        for (var n = codes.size(); n <= barcode.length(); n++) {
            var target = new Character[n];
            for (var i = 0; i < target.length; i++) target[i] = '?';

            for (var i = 0; i < barcode.length(); i++) {
                var token = barcode.charAt(i);
                if (token == '?') continue;

                var j = i % n;
                var stored = target[j];

                if (stored != '?' && stored != token) continue inner;
                else target[j] = token;
            }

            result = n;
            break;
        }

        return result;
    }
}
