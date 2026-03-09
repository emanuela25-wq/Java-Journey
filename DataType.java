public class DataType{
    static String[] name = {"Emanuela Nahan","Alysa Liu","Gigi Murin"};
    static int[] ageYear = {18, 21, 26};
    static String[] ageMonth = {"August","August","October"};
    static double[] rawSalary = {180000, 300000, 250000};
    static int[] dayWorks = {18,36,27};
    static double takeHomePay;
    static double bonus;
    

    public static void main(String[] args) {

        for (int i = 0; i < 3; i++) {
            if (dayWorks[i] > 20) {
                bonus = 100000;
                takeHomePay = (rawSalary[i] / 30) * dayWorks [i]+bonus;

        } else if (dayWorks [i] < 20) {
                bonus = 100000 * 0.35;
                takeHomePay = (rawSalary[i] / 30 ) * dayWorks [i] + bonus;
        }

            System.out.println("================================================");
            System.out.println(name[i]);
            System.out.println("Your age is " + ageYear[i] + " years old and born in "+ageMonth[i]);
            System.out.println("Raw Salary: Rp " + rawSalary[i]);
            System.out.println("Day Works: " + dayWorks[i] + " days");
            System.out.println("Bonus: Rp " + bonus);
            System.out.println("Take Home Payment: Rp "+ takeHomePay);
        }

    }
}
