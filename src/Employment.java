/**
 * Class whose objects represent payments from employments in a given pay period
 */
public class Employment {
    private String nameOfEmployer;
    private double amountToPay;

    /**
     * Constructor. The employer parameter is the name of the employer.
     * The payment parameter is the amount paid to the employee in the pay period in question.
     */
    public Employment(String employer, double payment) {
        nameOfEmployer =  employer;
        amountToPay = payment;
    }

    /**
     * Return the name of the employer
     @return
     */

    public String getEmployer() {
        return nameOfEmployer;
    }

    /**
     * Return the amount of payment
     @return
     */

    public double getPayment() {
        return amountToPay;
    }
}


