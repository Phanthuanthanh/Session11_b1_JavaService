package com.example.b1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void shouldCalculateCorrectly_WhenBaseWeightAndShortDistance() {
        double fee = calculator.calculateFee(0.8, 5);
        assertThat(fee).isEqualTo(50000.0);
    }

    @Test
    void shouldCalculateCorrectly_WhenIntegerWeightAndMidDistance() {
        double fee = calculator.calculateFee(3.0, 30.0);
        assertThat(fee).isEqualTo(170000.0);
    }

    @Test
    void shouldCalculateCorrectly_WhenFractionalWeightAndLongDistance() {
        double fee = calculator.calculateFee(2.3, 60.0);
        assertThat(fee).isEqualTo(310000.0);
    }

    @Test
    void shouldCalculateCorrectly_AtDistanceBoundaries() {
        double feeAt10 = calculator.calculateFee(1.0, 10.0);
        assertThat(feeAt10).isEqualTo(50000.0);

        double feeAt50 = calculator.calculateFee(1.0, 50.0);
        assertThat(feeAt50).isEqualTo(250000.0);
    }

    @Test
    void shouldThrowException_WhenInputIsNegativeOrZero() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 20))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(5, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}