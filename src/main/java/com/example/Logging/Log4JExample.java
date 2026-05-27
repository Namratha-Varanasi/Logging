package com.example.Logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class Log4JExample {

    private static final Logger logger = LogManager.getLogger(Log4JExample.class);

    public void process(){

        //System.out.println(logger.getClass().getName());
        logger.trace("Trace message");
        logger.debug("Debug message");
        logger.info("Info message");
        logger.warn("Warning message");
        logger.error("Error message");
        logger.fatal("Fatal message");
    }
}
