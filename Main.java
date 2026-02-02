import java.util.Scanner;

// Custom Exception
class InvalidInternException extends Exception {
    public InvalidInternException(String message) {
        super(message);
    }
}

// Candidate class
class Candidate {
    private String name;
    private String gender;
    private int percentage;

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }
}

public class Main {

    public static Candidate getCandidateDetails() throws InvalidInternException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the candidate Details");

        System.out.print("Name: ");
        String name = scanner.next();

        System.out.print("Gender: ");
        String gender = scanner.next();

        System.out.print("Enter Percentage in 10th: ");
        int percentage = scanner.nextInt();

        if (percentage < 50) {
            throw new InvalidInternException(
                    "Registration Failed. Percentage cannot be less than 50%.");
        }

        Candidate candidate = new Candidate();
        candidate.setName(name);
        candidate.setGender(gender);
        candidate.setPercentage(percentage);

        return candidate;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to InternHiring Tool");

        try {
            Candidate candidate = getCandidateDetails();
            System.out.println("Registration Successful");
        } catch (InvalidInternException e) {
            System.out.println(e.getMessage());
        }
    }
}
