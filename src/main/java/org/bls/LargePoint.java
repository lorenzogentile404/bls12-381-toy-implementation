package org.bls;

import static org.bls.BlsUtils.B;
import static org.bls.BlsUtils.R;
import static org.bls.BlsUtils.S;
import static org.bls.BlsUtils.SEED;

public class LargePoint extends Point<Fp2, LargePoint> {
  static final LargePoint POINT_AT_INFINITY =
      new LargePoint(new Fp2(new Fp("0"), new Fp("0")), new Fp2(new Fp("0"), new Fp("0")));
  static final Fp2 ZERO = new Fp2(new Fp("0"), new Fp("0"));
  static final Fp2 TWO = new Fp2(new Fp("2"), new Fp("0"));
  static final Fp2 THREE = new Fp2(new Fp("3"), new Fp("0"));

  public LargePoint(Fp2 x, Fp2 y) {
    this.x = x;
    this.y = y;
  }

  @Override
  LargePoint createPoint(Fp2 x, Fp2 y) {
    return new LargePoint(x, y);
  }

  @Override
  public boolean isOnCurve() {
    // Curve Fp2 equation: Y^2 = X^3 + B*(v+1) where v is the square root of nr2
    Fp2 twistCurveCoeff = new Fp2(B, B); // B*(1+v)
    Fp2 left = y.pow2();
    Fp2 right = x.pow3().add(twistCurveCoeff);
    return this.equals(POINT_AT_INFINITY) || left.equals(right);
  }

  @Override
  public boolean isInSubGroup() {
    // Reference: https://eips.ethereum.org/assets/eip-2537/fast_subgroup_checks
    // Verify psi(P) + SEED*P = 0
    return this.psi().add(this.mul(SEED)).equals(POINT_AT_INFINITY);
  }

  @Override
  LargePoint pointAtInfinity() {
      return POINT_AT_INFINITY;
  }

  @Override
  Fp2 zero() {
    return ZERO;
  }

  @Override
  Fp2 two() {
    return TWO;
  }

  @Override
  Fp2 three() {
    return THREE;
  }

  LargePoint psi() {
    return new LargePoint((x.conjugate()).mul(R), (y.conjugate()).mul(S));
  }

  boolean equals(LargePoint other) {
    return this.x.equals(other.x) && this.y.equals(other.y);
  }
}
