import java.util.Scanner;

import models.Item;
import models.User;

import services.AdminService;
import services.AuthService;
import services.OperatorService;
import services.SalesOrderService;
import services.PurchaseOrderService;
import services.ReportsService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();

        System.out.println("====== SMART INVENTORY SYSTEM ======");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User user = auth.login(username, password);

        if (user == null) {
            System.out.println("❌ Invalid username or password!");
            return;
        }

        System.out.println("✅ Login Successful! Welcome " + user.getUsername());
        System.out.println("Your Role: " + user.getRole());

        switch (user.getRole()) {
            case "ADMIN":
                adminMenu();
                break;
            case "MANAGER":
                managerMenu();
                break;
            case "OPERATOR":
                operatorMenu();
                break;
        }
    }

    // ========================= ADMIN MENU ============================
    public static void adminMenu() {

        Scanner sc = new Scanner(System.in);
        AdminService adminService = new AdminService();

        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Warehouse");
            System.out.println("2. Add Category");
            System.out.println("3. Add Supplier");
            System.out.println("4. Add User");
            System.out.println("5. View Warehouses");
            System.out.println("6. View Categories");
            System.out.println("7. View Suppliers");
            System.out.println("8. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt(); 
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Warehouse Name: ");
                    String wname = sc.nextLine();
                    System.out.print("Enter Location: ");
                    String wloc = sc.nextLine();
                    adminService.addWarehouse(wname, wloc);
                    break;

                case 2:
                    System.out.print("Enter Category Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String cdesc = sc.nextLine();
                    adminService.addCategory(cname, cdesc);
                    break;

                case 3:
                    System.out.print("Enter Supplier Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String scontact = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String semail = sc.nextLine();
                    adminService.addSupplier(sname, scontact, semail);
                    break;

                case 4:
                    System.out.print("Enter New Username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String pwd = sc.nextLine();
                    System.out.print("Enter Role (ADMIN/MANAGER/OPERATOR): ");
                    String role = sc.nextLine();
                    adminService.addUser(uname, pwd, role);
                    break;

                case 5:
                    adminService.getWarehouses().forEach(w ->
                        System.out.println(w.getWarehouseId() + " - " + w.getName())
                    );
                    break;

                case 6:
                    adminService.getCategories().forEach(c ->
                        System.out.println(c.getCategoryId() + " - " + c.getName())
                    );
                    break;

                case 7:
                    adminService.getSuppliers().forEach(s ->
                        System.out.println(s.getSupplierId() + " - " + s.getName())
                    );
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ========================= MANAGER MENU ============================
    public static void managerMenu() {

        Scanner sc = new Scanner(System.in);
        PurchaseOrderService pos = new PurchaseOrderService();

        while (true) {
            System.out.println("\n===== MANAGER MENU =====");
            System.out.println("1. Create Purchase Order");
            System.out.println("2. Receive Purchase Order");
            System.out.println("3. View Reports (coming next)");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Supplier ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter Warehouse ID: ");
                    int wid = sc.nextInt();
                    System.out.print("Enter Item ID: ");
                    int iid = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    pos.createPurchaseOrder(sid, wid, iid, qty);
                    break;

                case 2:
                    System.out.print("Enter Purchase Order ID to Receive: ");
                    int poid = sc.nextInt();
                    pos.receivePurchaseOrder(poid);
                    break;

                case 3:
                    ReportsService rs = new ReportsService();

                    System.out.println("\n-- REPORTS --");
                    System.out.println("1. Stock Report");
                    System.out.println("2. Low Stock Report");
                    System.out.println("3. Movement Report");
                    System.out.print("Enter choice: ");
                    int rc = sc.nextInt();

                    switch (rc) {
                    case 1: rs.stockReport(); break;
                    case 2: rs.lowStockReport(); break;
                    case 3: rs.movementReport(); break;
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ========================= OPERATOR MENU ============================
    public static void operatorMenu() {
        Scanner sc = new Scanner(System.in);
        OperatorService op = new OperatorService();
        SalesOrderService sos = new SalesOrderService();

        while (true) {
            System.out.println("\n===== OPERATOR MENU =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Update Stock");
            System.out.println("4. Create Sales Order");
            System.out.println("5. Cancel Sales Order");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category ID: ");
                    int catId = sc.nextInt(); sc.nextLine();

                    System.out.print("Enter Supplier ID: ");
                    int supId = sc.nextInt(); sc.nextLine();

                    System.out.print("Enter SKU: ");
                    String sku = sc.nextLine();

                    System.out.print("Enter Reorder Level: ");
                    int rl = sc.nextInt();

                    System.out.print("Enter Unit Price: ");
                    double price = sc.nextDouble();

                    Item item = new Item(0, name, catId, supId, sku, rl, price);
                    op.addItem(item);
                    break;

                case 2:
                    op.getItems().forEach(i ->
                        System.out.println(i.getItemId() + " - " + i.getName() + " | SKU: " + i.getSku())
                    );
                    break;

                case 3:
                    System.out.print("Enter Warehouse ID: ");
                    int w = sc.nextInt();
                    System.out.print("Enter Item ID: ");
                    int it = sc.nextInt();
                    System.out.print("Enter New Available Quantity: ");
                    int q = sc.nextInt();
                    op.updateStock(w, it, q);
                    break;

                case 4:
                    System.out.print("Enter Warehouse ID: ");
                    int w1 = sc.nextInt();
                    System.out.print("Enter Item ID: ");
                    int i1 = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int q1 = sc.nextInt();
                    sos.createSalesOrder(w1, i1, q1);
                    break;

                case 5:
                    System.out.print("Enter Sales Order ID to Cancel: ");
                    int oid = sc.nextInt();
                    sos.cancelOrder(oid);
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
