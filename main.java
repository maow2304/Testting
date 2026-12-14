public class main {
    public static final int[] systolic = {70, 250};
    public static final int[] diastolic = {40, 150};

    public main(int systolic, int diastolic) {
        if (systolic <= diastolic) {
            throw new IllegalArgumentException("systolic must be greater than diastolic");
        }
        if (systolic < 70 || systolic > 250) {
            throw new IllegalArgumentException("systolic must be between 70 and 250");
        }
        if (diastolic < 40 || diastolic > 150) {
            throw new IllegalArgumentException("diastolic must be between 40 and 150");
        }
    }

    public String คำนวณความดัน(int systolic, int diastolic) {
        if (systolic > 180 || diastolic > 120) {
            return "IllegalArgumentException";
        }
        if ((systolic >= 140 && systolic <= 180) || (diastolic >= 90 && diastolic <= 120)) {
            return "High";
        }
        if ((systolic >= 130 && systolic <= 139) || (diastolic >= 80 && diastolic <= 89)) {
            return "High ";
        }
        if (systolic >= 120 && systolic <= 129 && diastolic < 80) {
            return "AT_RISK";
        }
        if (systolic < 120 && diastolic < 80) {
            return "Normal";
        }
        if (systolic < 70 || systolic > 250 || diastolic < 40 || diastolic > 150) {
            return "IllegalArgumentException";
        }
        if (systolic < 90 && diastolic < 60) {
            return "Low";
        }
        return null;
        
    
    }
}
    

