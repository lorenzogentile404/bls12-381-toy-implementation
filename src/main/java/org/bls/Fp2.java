package org.bls;

public class Fp2 extends Field<Fp2> {
  Fp a; // real part
  Fp b; // imaginary part: coefficient of v

  public Fp2(Fp a, Fp b) {
    this.a = a;
    this.b = b;
  }

  @Override
  Fp2 add(Fp2 other) {
    return new Fp2(a.add(other.a), b.add(other.b));
  }

  @Override
  Fp2 sub(Fp2 other) {
    return new Fp2(a.sub(other.a), b.sub(other.b));
  }

  @Override
  Fp2 mul(Fp2 other) {
    // (a + b*v)(c + d*v) = (ac - bd) + (ad + bc)*v, since v^2 = -1
    Fp ac = a.mul(other.a);
    Fp bd = b.mul(other.b);
    Fp ad = a.mul(other.b);
    Fp bc = b.mul(other.a);
    return new Fp2(ac.sub(bd), ad.add(bc));
  }

  @Override
  Fp2 additiveInverse() {
    // Additive inverse of (a + b*v) is (-a - b*v)
    return new Fp2(a.additiveInverse(), b.additiveInverse());
  }

  @Override
  Fp2 multiplicativeInverse() {
    // 1 / P = 1 / (a + b*v) = (a - b*v) / (a^2 + b^2)
    Fp inverseOfDenominator = (a.pow2().add(b.pow2())).multiplicativeInverse(); // (a^2 + b^2)^(-1)
    return new Fp2(a.mul(inverseOfDenominator), (this.conjugate()).b.mul(inverseOfDenominator));
  }

  @Override
  Fp2 pow2() {
    return this.mul(this);
  }

  @Override
  Fp2 pow3() {
    return this.mul(this).mul(this);
  }

  Fp2 conjugate() {
    // Conjugate of (a + b*v) is (a - b*v)
    return new Fp2(a, b.mul(new Fp("-1")));
  }

  boolean equals(Fp2 other) {
    return a.equals(other.a) && b.equals(other.b);
  }

  public String toString() {
    return "(" + a + ") + (" + b + ")*v";
  }
}
