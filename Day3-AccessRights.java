public class AccessRights {

    static String checkPermission(int code, int flag) {
        return (code & flag) != 0 ? "Yes" : "No";
    }

    public static void main(String[] args) {

        int code = 5;

        String view = checkPermission(code, 1);
        String edit = checkPermission(code, 2);
        String delete = checkPermission(code, 4);

        System.out.println("Code " + code + " -> View: " + view
                + " | Edit: " + edit
                + " | Delete: " + delete);
    }
}
