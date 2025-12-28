import java.util.Scanner;

public class Kinematics_solver {

    private static double inputDouble(String text, double[] vars, int index) {
        while (true) {
            Scanner scan = new Scanner(System.in);
            System.out.print(text);

            try {
                boolean hasNinf = false;
                boolean hasPinf = false;
                for (int j = 0; j < vars.length; j++) {
                    if (vars[j] == Double.NEGATIVE_INFINITY) {
                        hasNinf = true;
                    }
                    if (vars[j] == Double.POSITIVE_INFINITY) {
                        hasPinf = true;
                    }
                }

                // Check if this is the last input (index 4)
                if (index == vars.length - 1) {
                    if (!hasNinf) {
                        System.out.println("q was automatically selected for this input");
                        return Double.NEGATIVE_INFINITY;
                    } else {
                        System.out.println("r was automatically selected for this input");
                        return Double.POSITIVE_INFINITY;
                    }
                }

                String input = scan.nextLine();

                if (input.equalsIgnoreCase("q") && !hasNinf) {
                    return Double.NEGATIVE_INFINITY;
                }
                if (input.equalsIgnoreCase("r") && !hasPinf) {
                    return Double.POSITIVE_INFINITY;
                }

                double value = Double.parseDouble(input);

                // Check if this is the 2nd last input (index 3)
                if (index == vars.length - 2) {
                    if (!hasNinf && !hasPinf) {
                        System.out.println("You must enter either 'q' or 'r' for this field.");
                        continue;
                    }
                }

                return value;
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a double, 'q' , or 'r' ");
            }
        }
    }

    public String solveKinematic(double[] variables) {
        // Mapping: 0:D (Distance), 1:V1 (Initial Velocity), 2:V2 (Final Velocity), 3:A
        // (Acceleration), 4:T (Time)
        double d = variables[0];
        double v1 = variables[1];
        double v2 = variables[2];
        double a = variables[3];
        double t = variables[4];

        double answer = 0;
        double answer2 = 0;

        boolean is2Answer = false;

        // CASE 1: DISTANCE (D) IS IGNORED
        // Base Equation: v2 = v1 + a*t
        if (d == Double.NEGATIVE_INFINITY) {
            if (v2 == Double.POSITIVE_INFINITY) {
                answer = v1 + (a * t);
            }
            if (v1 == Double.POSITIVE_INFINITY) {
                answer = v2 - (a * t);
            }
            if (a == Double.POSITIVE_INFINITY) {
                answer = (v2 - v1) / t;
            }
            if (t == Double.POSITIVE_INFINITY) {
                answer = (v2 - v1) / a;
            }
        }

        // CASE 2: FINAL VELOCITY (V2) IS IGNORED
        // Base Equation: d = v1*t + 0.5*a*t^2
        if (v2 == Double.NEGATIVE_INFINITY) {
            if (d == Double.POSITIVE_INFINITY) {
                answer = (v1 * t) + (0.5 * a * t * t);
            }
            if (v1 == Double.POSITIVE_INFINITY) {
                answer = (d - (0.5 * a * t * t)) / t;
            }
            if (a == Double.POSITIVE_INFINITY) {
                answer = (2 * (d - (v1 * t))) / (t * t);
            }
            if (t == Double.POSITIVE_INFINITY) {
                // Using Quadratic Formula: 0.5at^2 + v1t - d = 0
                double disc = (v1 * v1) - (4 * (0.5 * a) * (-d));
                answer = (-v1 + Math.sqrt(disc)) / (2 * (0.5 * a));
                if (disc != 0) {
                    answer2 = (-v1 - Math.sqrt(disc)) / (2 * (0.5 * a));
                    is2Answer = true;
                }
            }
        }

        // CASE 3: TIME (T) IS IGNORED
        // Base Equation: v2^2 = v1^2 + 2*a*d
        if (t == Double.NEGATIVE_INFINITY) {
            if (v2 == Double.POSITIVE_INFINITY) {
                answer = Math.sqrt((v1 * v1) + (2 * a * d));
            }
            if (v1 == Double.POSITIVE_INFINITY) {
                answer = Math.sqrt((v2 * v2) - (2 * a * d));
            }
            if (a == Double.POSITIVE_INFINITY) {
                answer = ((v2 * v2) - (v1 * v1)) / (2 * d);
            }
            if (d == Double.POSITIVE_INFINITY) {
                answer = ((v2 * v2) - (v1 * v1)) / (2 * a);
            }
        }

        // CASE 4: ACCELERATION (A) IS IGNORED
        // Base Equation: d = ((v1 + v2) / 2) * t
        if (a == Double.NEGATIVE_INFINITY) {
            if (d == Double.POSITIVE_INFINITY) {
                answer = ((v1 + v2) / 2) * t;
            }
            if (v1 == Double.POSITIVE_INFINITY) {
                answer = ((2 * d) / t) - v2;
            }
            if (v2 == Double.POSITIVE_INFINITY) {
                answer = ((2 * d) / t) - v1;
            }
            if (t == Double.POSITIVE_INFINITY) {
                answer = (2 * d) / (v1 + v2);
            }

            // CASE 5: INITIAL VELOCITY (V1) IS IGNORED
            // Base Equation: d = v2*t - 0.5*a*t^2
            if (v1 == Double.NEGATIVE_INFINITY) {
                if (d == Double.POSITIVE_INFINITY) {
                    answer = (v2 * t) - (0.5 * a * t * t);
                }
                if (v2 == Double.POSITIVE_INFINITY) {
                    answer = (d + (0.5 * a * t * t)) / t;
                }
                if (a == Double.POSITIVE_INFINITY) {
                    answer = (2 * (v2 * t - d)) / (t * t);
                }
                if (t == Double.POSITIVE_INFINITY) {
                    // Using Quadratic Formula: -0.5at^2 + v2t - d = 0
                    // Here: A = -0.5a, B = v2, C = -d
                    double aTerm = -0.5 * a;
                    double disc = (v2 * v2) - (4 * aTerm * (-d));
                    answer = (-v2 - Math.sqrt(disc)) / (2 * aTerm);
                    if (disc != 0) {
                        answer2 = (-v2 + Math.sqrt(disc)) / (2 * aTerm);
                        is2Answer = true;
                    }
                    // Note: We use the version that provides a positive time result
                }
            }
        }

        return String.valueOf(answer);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] variableNames = new String[] { "Distance", "Initial Velocity", "Final Velocity", "Acceleration",
                "Time" };
        double[] variables = new double[variableNames.length]; // D,V1, V2, A, T

        for (int i = 0; i < variableNames.length; i++) {
            variables[i] = inputDouble("Enter " + variableNames[i] + " (r) for required, (q) for not needed: ",
                    variables, i);
        }

    }
}
