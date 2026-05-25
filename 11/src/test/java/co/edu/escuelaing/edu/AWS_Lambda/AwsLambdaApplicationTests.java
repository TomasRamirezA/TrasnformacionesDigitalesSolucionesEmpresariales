package co.edu.escuelaing.edu.AWS_Lambda;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AwsLambdaApplicationTests {

    @Test
    void testSquare() {
        assertEquals(25, MathServices.square(5));
        assertEquals(0, MathServices.square(0));
        assertEquals(9, MathServices.square(3));
    }
}
