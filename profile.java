import java.util.ArrayList;
import java.util.List;

class DevOpsProfile {

    // Professional Profile Data Class
    static class Profile {
        String name = "AHSAN SARWAR"; // [cite: 30]
        String role = "DevOps Engineer (Intern)"; // [cite: 30]
        String location = "Liaquatpur, Punjab, Pakistan"; // [cite: 31]
        String education = "Bachelor of Computer Science (2022-2026)"; // [cite: 59]
        String university = "The Islamia University of Bahawalpur"; // [cite: 60]
        
        // Technical Skills Category [cite: 38]
        String[] dockerSkills = {"Lifecycle Management", "Dockerfile Creation", "Port Mapping", "Layer Caching"}; // [cite: 39]
        String[] cloudSkills = {"AWS EC2", "SSH Access Management", "Security Groups"}; // [cite: 40, 49]
        String[] linuxSkills = {"CLI Mastery", "Permissions (chmod/chown)", "User Management", "APT"}; // [cite: 42]
        String[] networkingSkills = {"OSI/TCP-IP", "Subnetting", "NAT/DNS/DHCP", "Routing"}; // [cite: 43]
    }

    public static void main(String[] args) {
        Profile myProfile = new Profile();

        System.out.println("============================================================");
        System.out.println("   INITIALIZING DEVOPS ENGINEER INTERN NODE: " + myProfile.name);
        System.out.println("============================================================");

        // Header Information
        System.out.println("STATUS: [ACTIVE]");
        System.out.println("ROLE:   " + myProfile.role);
        System.out.println("LOC:    " + myProfile.location);
        System.out.println("EDU:    " + myProfile.education);
        System.out.println("INST:   " + myProfile.university);
        System.out.println("------------------------------------------------------------");

        // Professional Summary [cite: 33]
        System.out.println("\n[PROFESSIONAL SUMMARY]");
        System.out.println("Motivated CS graduate with hands-on experience in Linux, Docker,");
        System.out.println("cloud infrastructure, and networking. Seeking a DevOps internship."); // [cite: 34, 37]

        // Technical Skill Matrix
        displaySkills("DOCKER & CONTAINERIZATION", myProfile.dockerSkills);
        displaySkills("CLOUD INFRASTRUCTURE", myProfile.cloudSkills);
        displaySkills("LINUX SYSTEM ADMIN", myProfile.linuxSkills);
        displaySkills("NETWORKING PROTOCOLS", myProfile.networkingSkills);

        // Recent Practical Victory [cite: 45]
        System.out.println("\n[RECENT TECHNICAL VICTORY]");
        System.out.println(">> Successfully containerized Flask App on Localhost:8080"); // [cite: 47, 48]
        System.out.println(">> Implemented Host-to-Container Port Mapping (8080:5000)"); // [cite: 48]

        System.out.println("\n============================================================");
        System.out.println("   END OF DATA FETCH | Ready for Deployment                ");
        System.out.println("============================================================");
    }

    private static void displaySkills(String category, String[] skills) {
        System.out.println("\n--- " + category + " ---");
        for (String skill : skills) {
            System.out.println(" [✔] " + skill);
        }
    }
}
