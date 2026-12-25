public class OgrenciNotSistemi {
    static class Teacher {
        String name, mpno, branch;

        Teacher(String name, String mpno, String branch) {
            this.name = name;
            this.mpno = mpno;
            this.branch = branch;
        }
    }

    static class Course {
        String name, code, prefix;
        int note, sozlu;
        double sozluOrani;
        Teacher teacher;

        Course(String name, String code, String prefix, double sozluOrani) {
            this.name = name;
            this.code = code;
            this.prefix = prefix;
            this.sozluOrani = sozluOrani;
        }

        void addTeacher(Teacher t) {
            if (t.branch.equals(prefix)) teacher = t;
            else System.out.println("Öğretmen ve ders bölümleri uyuşmuyor.");
        }

        void printTeacher() {
            System.out.println(name + " dersinin öğretmeni: " + (teacher == null ? "atanmadı" : teacher.name));
        }

        double ortalama() {
            return sozlu * sozluOrani + note * (1 - sozluOrani);
        }
    }

    static class Student {
        String name, stuNo;
        int classes;
        Course[] courses;
        double average;
        boolean isPass;

        Student(String name, int classes, String stuNo, Course... courses) {
            this.name = name;
            this.classes = classes;
            this.stuNo = stuNo;
            this.courses = courses;
        }

        void addBulkExamNote(int[] sinav, int[] sozlu) {
            for (int i = 0; i < courses.length; i++) {
                if (sinav[i] >= 0 && sinav[i] <= 100) courses[i].note = sinav[i];
                if (sozlu[i] >= 0 && sozlu[i] <= 100) courses[i].sozlu = sozlu[i];
            }
        }

        void calcAverage() {
            double toplam = 0;
            for (Course c : courses) toplam += c.ortalama();
            average = toplam / courses.length;
            isPass = average > 55;
        }

        void printNote() {
            System.out.println("Öğrenci: " + name + " (" + stuNo + ")");
            for (Course c : courses) System.out.println(c.name + ": sınav " + c.note + ", sözlü " + c.sozlu + ", ortalama " + c.ortalama());
            System.out.println("Genel ortalama: " + average);
            System.out.println(isPass ? "Sınıfı geçti." : "Sınıfta kaldı.");
        }
    }

    public static void main(String[] args) {
        Course mat = new Course("Matematik", "101", "MAT", 0.20);
        Course fizik = new Course("Fizik", "101", "FZK", 0.20);
        Course kimya = new Course("Kimya", "101", "KMY", 0.30);
        mat.addTeacher(new Teacher("Ayşe Yılmaz", "1", "MAT"));
        fizik.addTeacher(new Teacher("Mehmet Kaya", "2", "FZK"));
        kimya.addTeacher(new Teacher("Zeynep Demir", "3", "KMY"));
        mat.printTeacher();
        fizik.printTeacher();
        kimya.printTeacher();
        Student s = new Student("Ali", 4, "140144015", mat, fizik, kimya);
        s.addBulkExamNote(new int[]{50, 60, 70}, new int[]{80, 90, 40});
        s.calcAverage();
        s.printNote();
    }
}
