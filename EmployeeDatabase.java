class staff {
    int code;
    String name;

    staff(int c, String n) {
        code = c;
        name = n;
    }

    void display() {
        System.out.println("Code: " + code);
        System.out.println("Name: " + name);
    }
}

class teacher extends staff {
    String subject;
    String publication;

    teacher(int c, String n, String s, String p) {
        super(c, n);
        subject = s;
        publication = p;
    }

    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Publication: " + publication);
    }
}

class officer extends staff {
    String grade;

    officer(int c, String n, String g) {
        super(c, n);
        grade = g;
    }

    void display() {
        super.display();
        System.out.println("Grade: " + grade);
    }
}

class typist extends staff {
    int speed;

    typist(int c, String n, int s) {
        super(c, n);
        speed = s;
    }

    void display() {
        super.display();
        System.out.println("Speed: " + speed + " wpm");
    }
}

class regular extends typist {
    regular(int c, String n, int s) {
        super(c, n, s);
    }
}

class casual extends typist {
    int daily_wages;

    casual(int c, String n, int s, int d) {
        super(c, n, s);
        daily_wages = d;
    }

    void display() {
        super.display();
        System.out.println("Daily Wages: " + daily_wages);
    }
}

public class EmployeeDatabase {
    public static void main(String[] args) {
        teacher t = new teacher(1, "Ravi", "Math", "ABC Publications");
        officer o = new officer(2, "Neha", "Grade A");
        regular r = new regular(3, "Sumit", 70);
        casual c = new casual(4, "Pooja", 60, 500);

        t.display();
        System.out.println();
        o.display();
        System.out.println();
        r.display();
        System.out.println();
        c.display();
    }
}
