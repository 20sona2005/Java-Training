package InsurancePolicySystem;


public class MainPolicy {

    public static void main(String[] args) {

        Policy[] policies = new Policy[8];

        policies[0] = new MotorPolicy(101, PolicyStatus.ACTIVE, 500000);
        policies[1] = new HealthPolicy(102, PolicyStatus.ACTIVE, 25, 5000);
        policies[2] = new TravelPolicy(103, PolicyStatus.ACTIVE, 10, 200);
        policies[3] = new MotorPolicy(104, PolicyStatus.DRAFT, 800000);
        policies[4] = new HealthPolicy(105, PolicyStatus.ACTIVE, 45, 6000);
        policies[5] = new TravelPolicy(106, PolicyStatus.LAPSED, 15, 150);
        policies[6] = new MotorPolicy(107, PolicyStatus.CANCELLED, 600000);
        policies[7] = new HealthPolicy(108, PolicyStatus.ACTIVE, 55, 7000);

        System.out.println("INSURANCE POLICY DETAILS");
        System.out.println("------------------------");

        for (Policy p : policies) {

            System.out.println("Policy Number: " + p.getPolicyNumber());
            System.out.println("Status: " + p.getStatus());
            System.out.println("Premium: Rs. " + p.calculatePremium());

            System.out.println();
        }

    int[][] regionalPremiums = {
    {10000, 15000, 20000},
    {12000, 18000, 22000},
    {14000, 16000, 25000}
    };

System.out.println("REGIONAL PREMIUM COLLECTION");

for (int i = 0; i < regionalPremiums.length; i++) {

    int total = 0;

    for (int j = 0; j < regionalPremiums[i].length; j++) {
        total += regionalPremiums[i][j];
    }

    System.out.println("Region " + (i + 1) + " Total: Rs. " + total);
}

int[][] jaggedPremiums = {
    {10000, 15000},
    {12000, 18000, 22000},
    {14000, 16000, 25000, 30000}
};

System.out.println("\nJAGGED ARRAY PREMIUM COLLECTION");

for (int i = 0; i < jaggedPremiums.length; i++) {

    int total = 0;

    for (int j = 0; j < jaggedPremiums[i].length; j++) {
        total += jaggedPremiums[i][j];
    }

    System.out.println("Region " + (i + 1) + " Total: Rs. " + total);
}


Policy home = new HomePolicy(109, PolicyStatus.ACTIVE, 2000000);

System.out.println("HOME POLICY");
System.out.println("Policy Number: " + home.getPolicyNumber());
System.out.println("Status: " + home.getStatus());
System.out.println("Premium: Rs. " + home.calculatePremium());

    }
}

