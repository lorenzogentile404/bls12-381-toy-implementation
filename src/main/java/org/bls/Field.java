package org.bls;

public abstract class Field<T extends Field<T>> {

  abstract T add(T other);

  abstract T sub(T other);

  abstract T mul(T other);

  abstract T additiveInverse();

  abstract T multiplicativeInverse();

  abstract T pow2();

  abstract T pow3();
}
