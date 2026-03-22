public class question8 {
    static class Hospital
    {
        String hospitalName;
        String location;

        Hospital(String hospitalName, String location)
        {
            this.hospitalName = hospitalName;
            this.location = location;
        }
        void showDetails()
        {
            System.out.println("Hospital Name: " + hospitalName + "\nLocation: " + location);
        }
    }
    static class Doctor extends Hospital
    {
        String doctorName;
        String specialization;

        Doctor(String hospitalName, String location,String doctorName,String specialization)
        {
            super(hospitalName, location);
            this.hospitalName = hospitalName;
            this.specialization = specialization;
        }
        @Override
        void showDetails()
        {
            System.out.println("Hospital Name: " + hospitalName + "\nLocation: " + location +"\nHospital Name: " + hospitalName + "\nSpecialazation: " + specialization);
        }
    }
    static class Patient extends Doctor
    {
        String patientName;
        double consultationFee;
        Patient(String hospitalName, String location, String doctorName,String specialization,String patientName,double consultationFee)
        {
            super(hospitalName, location, doctorName, specialization);
            this.patientName = patientName;
            this.consultationFee = consultationFee;
        }
        @Override
        void showDetails()
        {
            System.out.println("Hospital Name: " + hospitalName + "\nLocation: " + location + "\nSpecialization: " + specialization + "\nPatient Name: " + patientName + "\nConsulatation Fee: " + consultationFee);
    }
    
}
    public static void main(String[] args) {
        Patient p1 = new Patient("Chaudhary & Chaudhary Hospital", "Palanpur Chowk", "Shubham Chaudhary", "MBBS & ABCD", "Bhavesh Chauhan", 200.00);
        p1.showDetails();
    
    }
}
