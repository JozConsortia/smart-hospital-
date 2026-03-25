package shtms.util;

/**
 * Centralises all JSP view paths and URL patterns.
 */
public final class ViewConstants {
    private ViewConstants() {}

    // Base paths
    public static final String BASE_PATH = "/WEB-INF/views/";

    // Appointment views
    public static final String APPOINTMENT_LIST = BASE_PATH + "appointmentList.jsp";
    public static final String APPOINTMENT_FORM = BASE_PATH + "appointmentForm.jsp";

    // Department views
    public static final String DEPARTMENT_LIST = BASE_PATH + "departmentList.jsp";
    public static final String DEPARTMENT_FORM = BASE_PATH + "departmentForm.jsp";

    // Doctor views
    public static final String DOCTOR_LIST = BASE_PATH + "doctorList.jsp";
    public static final String DOCTOR_FORM = BASE_PATH + "doctorForm.jsp";

    // Medication views
    public static final String MEDICATION_LIST = BASE_PATH + "medicationList.jsp";
    public static final String MEDICATION_FORM = BASE_PATH + "medicationForm.jsp";

    // Patient views
    public static final String PATIENT_LIST = BASE_PATH + "patientList.jsp";
    public static final String PATIENT_FORM = BASE_PATH + "patientForm.jsp";

    // Prescription views
    public static final String PRESCRIPTION_LIST = BASE_PATH + "prescriptionList.jsp";
    public static final String PRESCRIPTION_FORM = BASE_PATH + "prescriptionForm.jsp";

    // Error page
    public static final String ERROR_PAGE = BASE_PATH + "error.jsp";
}