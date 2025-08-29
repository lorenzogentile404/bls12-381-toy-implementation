import org.bls.Fp;
import org.bls.Fp2;
import org.bls.LargePoint;
import org.bls.SmallPoint;
import org.junit.jupiter.api.Test;

public class BlsTest {

  @Test
  void smallPointAtInfinity() {
    SmallPoint P = new SmallPoint(new Fp("0"), new Fp("0"));
    assert(P.isOnCurve());
    assert(P.isInSubGroup());
  }

  // TODO: debug
  @Test
  void validG1Point() {
    SmallPoint P = new SmallPoint(new Fp("2785738703903223545580369628649929040684271395619161760651446626563170902894004940114133510733672348302918598266710"), new Fp("1035615711061906202436722650973739583947056337149537102079762003019341616141809111118205621579370287589907729297390"));
    assert(P.isOnCurve());
    assert(P.isInSubGroup());
  }

  @Test
  void largePointAtInfinity() {
    LargePoint P = new LargePoint(new Fp2(new Fp("0"), new Fp("0")), new Fp2(new Fp("0"), new Fp("0")));
    assert(P.isOnCurve());
    assert(P.isInSubGroup());
  }

  // TODO: debug
  @Test
  void validG2Point() {
    LargePoint P = new LargePoint(new Fp2(new Fp("2815418939088934777550903012090769598110156816569725698871425997490783434368509074706850988788218913432588484532624"), new Fp("400266437529378555485708074379811293632315818196528852357999018172242387282628645264295832602722480739201022157919")), new Fp2(new Fp("489681009449450417276522363075877576556924941649752740629703602242544950786943768071442268430945878294695078531934"), new Fp("3322520290085357519082563500142322050078952512858693984063747277667194373051004368399046259265839057484768546033989")));
    assert(P.isOnCurve());
    assert(P.isInSubGroup());
  }
}
