package org.bls;

import java.math.BigInteger;

public abstract class Point<F extends Field<F>, P extends Point<F, P>> {
  F x;
  F y;

  abstract P createPoint(F x, F y);

  abstract public boolean isOnCurve();

  abstract public boolean isInSubGroup();

  abstract P pointAtInfinity();

  abstract F zero();

  abstract F two();

  abstract F three();

  P add(P other) {
    if (this.equals(pointAtInfinity())) {
      return other;
    }
    if (other.equals(pointAtInfinity())) {
      return createPoint(this.x, this.y);
    }
    if (this.x.equals(other.x) && this.y.equals(other.y.additiveInverse())) {
      return pointAtInfinity();
    }
    F slope;
    if (this.x.equals(other.x) && this.y.equals(other.y)) {
      // Point doubling
      F numerator = three().mul(this.x.pow2());
      F denominator = two().mul(this.y);
      if (denominator.equals(zero())) {
        return pointAtInfinity();
      }
      slope = numerator.mul(denominator.multiplicativeInverse());
    } else {
      // !this.x.equals(other.x)
      // Point multiplication
      F numerator = other.y.sub(this.y);
      F denominator = other.x.sub(this.x);
      slope = numerator.mul(denominator.multiplicativeInverse());
    }
    F xRes = slope.pow2().sub(this.x).sub(other.x);
    F yRes = slope.mul(this.x.sub(xRes)).sub(this.y);
    return createPoint(xRes, yRes);
  }

  P mul(BigInteger scalar) {
    if (scalar.equals(BigInteger.ZERO)) {
      return pointAtInfinity();
    }
    if (scalar.equals(BigInteger.ONE)) {
      return createPoint(this.x, this.y);
    }
    P result = pointAtInfinity();
    P addend = createPoint(this.x, this.y);
    int bitLength = scalar.bitLength();
    // Double-and-add algorithm
    for (int i = bitLength - 1; i >= 0; i--) {
      // Double the result
      result = result.add(result);
      if (scalar.testBit(i)) {
        // Add addend to the result if the i-th bit is 1
        result = result.add(addend);
      }
    }
    return result;
  }
}
