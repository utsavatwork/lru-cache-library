package com.utsav.utils;

import java.io.PrintWriter;

public final class Logger {
  private static Logger instance;
  private final PrintWriter out;
  
  private Logger() {
    this.out = IOStream.output();
  }

  public static synchronized Logger getInstance() {
    if (instance == null) {
      instance = new Logger();
    }
    return instance;
  }

  public void info(String info) {
    String callerClassName = resolveCallerClassName();
    out.println("[" + callerClassName + "] " + info);
  }

  private String resolveCallerClassName() {
    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

    for (StackTraceElement frame : stackTrace) {
      String className = frame.getClassName();
      if (!className.equals(Thread.class.getName()) && !className.equals(Logger.class.getName())) {
        return className;
      }
    }

    return "UnknownClass";
  }
}
