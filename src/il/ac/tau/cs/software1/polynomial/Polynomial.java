package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	private double[] coefficients;
	private int degree;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[] { 0.0 };
		this.degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
		int deg = coefficients.length - 1;
		while (deg > 0 && this.coefficients[deg] == 0.0) {
			deg--;
		}
		this.degree = deg;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.degree) {
			return 0.0;
		} else {
			return this.coefficients[n];
		}
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > this.degree) {
			if (c == 0.0) {
				return;
			} else {
				this.degree = n;
			}
			if (n >= this.coefficients.length) {
				double[] newCoefficients = new double[n + 1];
				for (int i = 0; i < this.coefficients.length; i++) {
					newCoefficients[i] = this.coefficients[i];
				}
				newCoefficients[n] = c;
				this.coefficients = newCoefficients;
			} else {
				this.coefficients[n] = c;
			}
		} else {
			if (n == this.degree && c == 0.0) {
				this.coefficients[n] = c;
				int deg = this.degree;
				while (deg > 0 && this.coefficients[deg] == 0.0) {
					deg--;
				}
				this.degree = deg;
				double[] newCoefficients = new double[this.degree + 1];
				for (int i = 0; i < newCoefficients.length; i++) {
					newCoefficients[i] = this.coefficients[i];
				}
				this.coefficients = newCoefficients;
			} else {
				this.coefficients[n] = c;

			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.degree, polynomial.degree);
		double[] newCoefficients = new double[maxDegree + 1];
		for (int i = 0; i <= maxDegree; i++) {
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial result = new Polynomial(newCoefficients);
		return result;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] a_coefficients = new double[this.degree + 1];
		for (int i = 0; i <= this.degree; i++) {
			a_coefficients[i] = this.coefficients[i] * a;
		}
		Polynomial a_result = new Polynomial(a_coefficients);
		return a_result;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i = 0; i <= this.degree; i++) {
			result += this.coefficients[i] * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.degree == 0) {
			return new Polynomial();
		}
		double[] newCoefficients = new double[this.degree];
		for (int i = 1; i <= this.degree; i++) {
			newCoefficients[i - 1] = i * this.coefficients[i];
		}
		Polynomial result = new Polynomial(newCoefficients);
		return result;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		if (this.getFirstDerivation().computePolynomial(x) == 0.0 && this.getFirstDerivation().getFirstDerivation().computePolynomial(x) != 0.0) {
				return true;
			}
		else {
			return false;
	}
}
}