package Runner;

import Steps.BugFormSteps;

public class TestRunner {

    public static void main(String[] args) {

        BugFormSteps steps = new BugFormSteps();

        try {

            steps.openPage();
            steps.fillForm();
            steps.submitForm();

            boolean result = steps.validate();

            if (result) {
                System.out.println("TEST PASSED ✔");
            } else {
                System.out.println("TEST FAILED ✘");
            }

            steps.close();

        } catch (Exception e) {

            System.out.println("ERROR GENERAL: " + e.getMessage());

            steps.close();
        }
    }
}