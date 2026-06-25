package civiceye;
import java.util.Scanner;

public class Main {

    public static String getSmartResponse(String incident, int severity) {

        incident = incident.toLowerCase();

        if(incident.contains("traffic")) {
            return "🚑 Ambulance Assigned.\n"
                    + "👮 Police Notified.\n"
                    + "🚦 Traffic Diversion Activated.\n"
                    + "Estimated Arrival Time: 5 Minutes.";
        }

        if(incident.contains("road")) {
            return "🛣 Road Maintenance Team Assigned.\n"
                    + "🔍 Inspection Started.\n"
                    + "Repair Crew Dispatched.";
        }

        if(incident.contains("fire")) {
            return "🔥 Fire Department Alerted.\n"
                    + "🚒 Fire Engine Dispatched.\n"
                    + "Emergency Team En Route.";
        }

        if(incident.contains("medical")) {
            return "🏥 Medical Emergency Registered.\n"
                    + "🚑 Ambulance Assigned.\n"
                    + "Nearest Hospital Notified.";
        }

        if(incident.contains("water")) {
            return "💧 Water Leakage Reported.\n"
                    + "🔧 Maintenance Team Assigned.\n"
                    + "Containment Process Started.";
        }

        if(incident.contains("street light")) {
            return "💡 Street Light Failure Reported.\n"
                    + "⚡ Electrical Team Assigned.";
        }

        if(incident.contains("power")) {
            return "⚡ Power Outage Reported.\n"
                    + "Electrical Department Notified.";
        }

        if(incident.contains("garbage")) {
            return "🗑 Sanitation Team Assigned.\n"
                    + "Cleanup Scheduled.";
        }

        if(severity >= 8) {
            return "🚨 High Priority Incident.\n"
                    + "Emergency Response Team Dispatched.";
        }

        if(severity >= 5) {
            return "📋 Incident Logged.\n"
                    + "Field Team Assigned.";
        }

        return "✅ Incident Registered Successfully.\n"
                + "Awaiting Inspection.";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BSTIncidentManager bst = new BSTIncidentManager();
        AVLComplaintManager avl = new AVLComplaintManager();
        SortingModule sorting = new SortingModule();

        GraphCityNetwork city = new GraphCityNetwork(6);

        city.addRoad(0,1);
        city.addRoad(0,2);
        city.addRoad(1,3);
        city.addRoad(2,4);
        city.addRoad(4,5);

        while(true) {

            System.out.println("\n====================================");
            System.out.println("      CIVICEYE SMART CITY SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Incident");
            System.out.println("2. Search Incident");
            System.out.println("3. Display All Incidents");
            System.out.println("4. Add Complaint");
            System.out.println("5. Display Complaints");
            System.out.println("6. Find Nearest Response Team (BFS)");
            System.out.println("7. Emergency Route Optimization");
            System.out.println("8. Sort Severity Levels");
            System.out.println("9. Resource Allocation");
            System.out.println("10. Exit");

            System.out.print("\nEnter Choice: ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Incident ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("\nSelect Incident Type");
                    System.out.println("1. Traffic Accident");
                    System.out.println("2. Road Damage");
                    System.out.println("3. Fire Emergency");
                    System.out.println("4. Medical Emergency");
                    System.out.println("5. Water Leakage");
                    System.out.println("6. Other Incident");

                    int typeChoice = sc.nextInt();
                    sc.nextLine();

                    String type = "";

                    switch(typeChoice) {

                        case 1:
                            type = "Traffic Accident";
                            break;

                        case 2:
                            type = "Road Damage";
                            break;

                        case 3:
                            type = "Fire Emergency";
                            break;

                        case 4:
                            type = "Medical Emergency";
                            break;

                        case 5:
                            type = "Water Leakage";
                            break;

                        case 6:
                            System.out.print("Describe Incident: ");
                            type = sc.nextLine();
                            break;

                        default:
                            type = "Unknown Incident";
                    }

                    System.out.print("Enter Severity (1-10): ");
                    int severity = sc.nextInt();

                    String status =
                            getSmartResponse(type, severity);

                    Incident incident =
                            new Incident(
                                    id,
                                    type,
                                    severity,
                                    status);

                    bst.addIncident(incident);

                    System.out.println("\n✓ INCIDENT REGISTERED SUCCESSFULLY");
                    System.out.println(status);

                    break;

                case 2:

                    System.out.print("Enter Incident ID To Search: ");

                    int searchId = sc.nextInt();

                    Incident found =
                            bst.searchIncident(searchId);

                    if(found != null)
                        System.out.println(found);
                    else
                        System.out.println("Incident Not Found.");

                    break;

                case 3:

                    System.out.println("\n----- INCIDENT REPORT -----");

                    bst.displayIncidents();

                    break;

                case 4:

                    System.out.print("Enter Complaint ID: ");

                    int complaintId = sc.nextInt();

                    avl.addComplaint(complaintId);

                    System.out.println(
                            "Complaint Registered Successfully.");

                    break;

                case 5:

                    System.out.println(
                            "\nRegistered Complaints:");

                    avl.displayComplaints();

                    break;

                case 6:

                    System.out.println(
                            "\nNearest Response Teams:");

                    city.BFS(0);

                    System.out.println(
                            "\nResponse Unit Located Successfully.");

                    break;

                case 7:

                    int graph[][] = {

                            {0,4,2,0,0,0},
                            {4,0,1,5,0,0},
                            {2,1,0,8,10,0},
                            {0,5,8,0,2,6},
                            {0,0,10,2,0,3},
                            {0,0,0,6,3,0}
                    };

                    System.out.println(
                            "\nFastest Emergency Routes:");

                    DijkstraRouting d =
                            new DijkstraRouting();

                    d.dijkstra(graph,0);

                    break;

                case 8:

                    int severityArray[] =
                            {8,3,9,2,7,5,1,6};

                    System.out.println(
                            "\nSorted Severity Ranking:");

                    sorting.sortSeverity(severityArray);

                    break;

                case 9:

                    int value[] =
                            {60,100,120};

                    int weight[] =
                            {10,20,30};

                    int capacity = 50;

                    int result =
                            KnapsackModule.knapsack(
                                    capacity,
                                    weight,
                                    value,
                                    3);

                    System.out.println(
                            "\nMaximum Resource Allocation Value = "
                                    + result);

                    System.out.println(
                            "Emergency Resources Optimally Allocated.");

                    break;

                case 10:

                    System.out.println(
                            "\nThank You For Using CivicEye!");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice.");
            }
        }
    }
}