package org.bls;

import static org.bls.BlsUtils.B;
import static org.bls.BlsUtils.BETA;
import static org.bls.BlsUtils.SEED;

public class SmallPoint extends Point<Fp, SmallPoint> {
  static final SmallPoint POINT_AT_INFINITY = new SmallPoint(new Fp("0"), new Fp("0"));
  static final Fp ZERO = new Fp("0");
  static final Fp TWO = new Fp("2");
  static final Fp THREE = new Fp("3");

  public SmallPoint(Fp x, Fp y) {
    this.x = x;
    this.y = y;
  }

  @Override
  SmallPoint createPoint(Fp x, Fp y) {
    return new SmallPoint(x, y);
  }

  @Override
  public boolean isOnCurve() {
    // Curve Fp equation: Y^2 = X^3+B (mod p)
    Fp left = y.pow2();
    Fp right = x.pow3().add(B);
    return this.equals(POINT_AT_INFINITY) || left.equals(right);
  }

  @Override
  public boolean isInSubGroup() {
    // Reference: https://eips.ethereum.org/assets/eip-2537/fast_subgroup_checks
    // Verify phi(P) + SEED^2*P = 0
    return (this.phi().add(this.mul(SEED).mul(SEED))).equals(POINT_AT_INFINITY);
  }

  @Override
  SmallPoint pointAtInfinity() {
      return POINT_AT_INFINITY;
  }

  @Override
  Fp zero() {
    return ZERO;
  }

  @Override
  Fp two() {
      return TWO;
  }

  @Override
  Fp three() {
      return THREE;
  }

  SmallPoint phi() {
    return new SmallPoint(BETA.mul(x), y);
  }

  boolean equals(SmallPoint other) {
    return this.x.equals(other.x) && this.y.equals(other.y);
  }
}
