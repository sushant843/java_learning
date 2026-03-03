import java.util.Scanner;
class Staff {
    int code;
    String name;
    void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter staff code: ");
        code = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter staff name: ");
        name = sc.nextLine();
    }
    void display() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
    }
}
class Teacher extends Staff {
    String subject;
    String publication;
    void getData() {
        super.getData();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter subject: ");
        subject = sc.nextLine();
        System.out.print("Enter publication: ");
        publication = sc.nextLine();
    }
    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Publication: " + publication);
    }
}
class Officer extends Staff {
    String grade;
    void getData() {
        super.getData();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grade: ");
        grade = sc.nextLine();
    }
    void display() {
        super.display();
        System.out.println("Grade: " + grade);
    }
}
class Typist extends Staff {
    int speed;
    void getData() {
        super.getData();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter typing speed (wpm): ");
        speed = sc.nextInt();
    }
    void display() {
        super.display();
        System.out.println("Typing Speed: " + speed + " wpm");
    }
}
class Regular extends Typist {
    void getData() {
        super.getData();
    }
    void display() {
        System.out.println("Regular Typist Details:");
        super.display();
    }
}
class Casual extends Typist {
    double dailyWages;
    void getData() {
        super.getData();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter daily wages: ");
        dailyWages = sc.nextDouble();
    }
    void display() {
        System.out.println("Casual Typist Details:");
        super.display();
        System.out.println("Daily Wages: " + dailyWages);
    }
}
public class StaffDatabase {
    public static void main(String[] args) {
        System.out.println("\n--- Teacher Details ---");
        Teacher t = new Teacher();
        t.getData();
        t.display();
        System.out.println("\n--- Officer Details ---");
        Officer o = new Officer();
        o.getData();
        o.display();
        System.out.println("\n--- Regular Typist Details ---");
        Regular r = new Regular();
        r.getData();
        r.display();
        System.out.println("\n--- Casual Typist Details ---");
        Casual c = new Casual();
        c.getData();
        c.display();
    }
}
