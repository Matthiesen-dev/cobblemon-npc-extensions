package dev.matthiesen.cobblemon_npc_extensions.common.util;

import java.time.Instant;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringUtils {
    private static final Pattern DURATION = Pattern.compile("\\s*([+-]?[0-9]+)\\s*([a-zA-Z]+)\\s*");

    public static long convertToSeconds(String input) {
        Matcher matcher = DURATION.matcher(input);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid duration: " + input);
        }
        long amount = Long.parseLong(matcher.group(1));
        String unit = matcher.group(2).toLowerCase(Locale.ROOT);

        long unitSeconds = switch (unit) {
            case "w", "week", "weeks" -> 604800;
            case "d", "day", "days" -> 86400;
            case "h", "hour", "hours" -> 3600;
            case "m", "minute", "minutes" -> 60;
            case "s", "second", "seconds" -> 1;
            default -> throw new IllegalArgumentException("Unknown unit: " + unit);
        };
        return Math.multiplyExact(amount, unitSeconds);
    }

    public static long convertToSecondsFromNow(String input) {
        long seconds = convertToSeconds(input);
        if (seconds < 0) {
            throw new IllegalArgumentException("The provided time is in the past");
        }
        return Instant.now().plusSeconds(seconds).getEpochSecond();
    }
}
