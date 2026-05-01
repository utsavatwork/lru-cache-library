package com.utsav.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;

public final class IOStream {
  private static final BufferedReader inputStream = new BufferedReader(new InputStreamReader(System.in));
  private static final PrintWriter outputStream = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

  private IOStream() {}

  public static BufferedReader input() {
    return inputStream;
  }

  public static PrintWriter output() {
    return outputStream;
  }

  public static void println(Object value) {
    outputStream.println(value);
    outputStream.flush();
  }
  
  public static void print(Object value) {
    outputStream.print(value);
    outputStream.flush();
  }
}
