public class AccessRightsChecker {

    public static void main(String[] args) {

        int code = 5;

        int view = 1;
        int edit = 2;
        int delete = 4;

        String viewResult = (code & view) != 0 ? "Yes" : "No";
        String editResult = (code & edit) != 0 ? "Yes" : "No";
        String deleteResult = (code & delete) != 0 ? "Yes" : "No";

        System.out.println("Code " + code
                + " -> View: " + viewResult
                + " | Edit: " + editResult
                + " | Delete: " + deleteResult);
    }
}