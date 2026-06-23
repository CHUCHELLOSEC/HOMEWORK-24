package org.skypro.counter.exception;
//test
public class DivisionByZeroException extends RuntimeException {
   // Конструктор по умолчанию
   public DivisionByZeroException() {
      super("На ноль делить нельзя");
   }
}