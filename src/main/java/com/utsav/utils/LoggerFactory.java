package com.utsav.utils;

public final class LoggerFactory {
  private LoggerFactory() {}

  public static Logger getLogger(Class<?> clazz) {
    return Logger.getInstance();
  }
}