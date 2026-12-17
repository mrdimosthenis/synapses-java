import static org.junit.Assert.*;
import org.junit.Test;
import com.github.mrdimosthenis.synapses.Net;

/**
 * @hidden
 */
public class ParallelTest {

    private final double[] inputValues = {0.3, -0.2};
    private final double[] expectedOutput = {0.7};

    @Test
    public void predictAndParPredictMatch() {
        Net net = new Net(new int[]{2, 3, 1}, 42L);
        assertArrayEquals(
                net.predict(inputValues),
                net.parPredict(inputValues),
                0.0
        );
    }

    @Test
    public void fitAndParFitMatch() {
        Net serial = new Net(new int[]{2, 3, 1}, 42L);
        Net parallel = new Net(new int[]{2, 3, 1}, 42L);

        serial.fit(0.5, inputValues, expectedOutput);
        parallel.parFit(0.5, inputValues, expectedOutput);

        assertArrayEquals(
                serial.predict(inputValues),
                parallel.predict(inputValues),
                0.0
        );
        assertEquals(serial.json(), parallel.json());
    }
}
