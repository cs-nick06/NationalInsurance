import java.util.ArrayList;

public class NIRecord {
    /**
     * Class representing an employees record of employment for a given pay period
     */

    //The word 'final' in the declarations below indicate that the value of the variable
    //is set once, and thereafter cannot be changed
    private static final double LOWER_EARNINGS_LIMIT = 533;
    private static final double PRIMARY_THRESHOLD = 1048;
    private static final double UPPER_EARNINGS_LIMIT = 4189;

    private String name;
    private String niNumber;
    private ArrayList<Employment> listOfJobs = new ArrayList<>();

    /**
     * The niNumber parameter is the National Insurance "Number" of the employee.
     */
    public NIRecord(String name, String niNumber) {
        this.name = name;
        this.niNumber = niNumber;
    }

    /**
     * Add an employment to the employees record.
     */
    public void addEmployment(Employment employ) {
        listOfJobs.add(employ);
    }

    /**
     * Method that returns the number of employments for this employee.
     */
    public int getNumEmployments() {
        return listOfJobs.size();
    }

    /**
     * Return the employment at position (pos (this is assumed to be an index into an ArrayList of Employments)).
     * If pos is less than 0, or greater than or equal to the number of employments, this method should return null.
     */
    public Employment getEmployment(int pos) {
        // Get a specific job, else return null
        if (pos >= 0 && pos < listOfJobs.size()) {
            return listOfJobs.get(pos);
        } else {



            return null;
        }
    }

    /**
     * Determine whether the employee has "got their stamps" for the period in question
     * The method should return true if, and only if, at least one of the employee's
     * employments has paid a sum greater than or equal to the Lower Earnings Limit
     */
    public boolean meetsCriteria() {
        for (Employment job: listOfJobs) {
            if (job.getPayment() >= LOWER_EARNINGS_LIMIT) {
                // if it has a reasonable pay then return boolean
                return true;

            }
        }
        return false; // If payment is unreasonable.
    }

    /**
     * Return the total NI payable for the period in question. You have to calculate
     * the NI payable for each employment, and add them together.
     */

    public double getTotalNI() {
        double totalNI = 0.0; // Initialising NI to 0

        for (int i = 0; i < listOfJobs.size();  i++){

            Employment job = listOfJobs.get(i); // Get in depth details of the available jobs
            double payment = job.getPayment();

            if (payment <= PRIMARY_THRESHOLD ) {
                totalNI = totalNI + 0.0; // Only if the payment is less than threshold

            } else if (payment > PRIMARY_THRESHOLD && payment <= UPPER_EARNINGS_LIMIT ){
                double extra  = payment - PRIMARY_THRESHOLD;
                double ni = extra * 0.08;
                totalNI = totalNI + ni;


            } else if ( payment > UPPER_EARNINGS_LIMIT){ // If payment is greatet

                double middlePart = UPPER_EARNINGS_LIMIT - PRIMARY_THRESHOLD;
                double highPart = payment - UPPER_EARNINGS_LIMIT;
                double ni = (middlePart * 0.08) + ( highPart * 0.02 );

                totalNI = totalNI + ni;
            }
        }

        return totalNI;
    }
}

