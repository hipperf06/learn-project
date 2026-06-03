#include <Servo.h>

// DJI ESC + 2212 motor usually expects 50Hz PWM (20ms period)
// with pulse width in the 1000us~2000us range.
static constexpr uint8_t ESC_PIN = 9;
static constexpr int PWM_MIN_US = 1000;
static constexpr int PWM_START_US = 1120;  // Starting torque for common 2212 motors.
static constexpr int PWM_MAX_US = 2000;
static constexpr unsigned long ARMING_TIME_MS = 3000;

Servo esc;

void setEscPulseUs(int pulseUs) {
  pulseUs = constrain(pulseUs, PWM_MIN_US, PWM_MAX_US);
  esc.writeMicroseconds(pulseUs);
}

void setup() {
  esc.attach(ESC_PIN, PWM_MIN_US, PWM_MAX_US);

  // Arm ESC at minimum throttle before giving startup throttle.
  setEscPulseUs(PWM_MIN_US);
  delay(ARMING_TIME_MS);

  // Give enough throttle to let 2212 motor spin reliably.
  setEscPulseUs(PWM_START_US);
}

void loop() {
  // Keep current throttle. Replace with your control logic if needed.
  delay(20);
}
