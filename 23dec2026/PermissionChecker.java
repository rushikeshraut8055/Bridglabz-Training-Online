public class PermissionChecker {
    public static void main(String[] args) {

        int permissionCode = 5;

        boolean view = (permissionCode & 1) != 0;
        boolean edit = (permissionCode & 2) != 0;
        boolean delete = (permissionCode & 4) != 0;

        System.out.println("Code " + permissionCode +
            " -> View: " + (view ? "Yes" : "No") +
            " | Edit: " + (edit ? "Yes" : "No") +
            " | Delete: " + (delete ? "Yes" : "No"));
    }
}