package net.wzz.forever_love_sword.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ForeverLogger {
    private static final Logger LOGGER = LoggerFactory.getLogger("ForeverLoveSword");

    public static Logger getLogger() {
        return LOGGER;
    }

    public static void println(String format) {
        LOGGER.info(format);
    }
}
