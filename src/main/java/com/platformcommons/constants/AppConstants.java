package com.platformcommons.constants;

public class AppConstants {

    private AppConstants() {}

    public static final class ErrorMessages {
        private ErrorMessages() {}

        public static final String STUDENT_CODE_EXISTS = "Student code already exists: ";
        public static final String STUDENT_NOT_FOUND_BY_ID = "Student not found with id: ";
        public static final String STUDENT_NOT_FOUND_BY_CODE = "Student not found: ";
        public static final String COURSE_NOT_FOUND_BY_ID = "Course not found with id: ";
        public static final String EMAIL_ALREADY_IN_USE = "Email already in use";
        public static final String INVALID_CREDENTIALS = "Invalid credentials";
        public static final String INVALID_STUDENT_CREDENTIALS = "Invalid student code or date of birth";
        public static final String INVALID_DATE_FORMAT = "Invalid date format. Use yyyy-MM-dd";
        public static final String UNEXPECTED_ERROR = "An unexpected error occurred: ";
    }

    public static final class SuccessMessages {
        private SuccessMessages() {}

        public static final String ADMIN_LOGIN_SUCCESS = "Admin login successful";
        public static final String STUDENT_LOGIN_SUCCESS = "Student login successful";
    }

    public static final class Roles {
        private Roles() {}

        public static final String ADMIN = "ADMIN";
        public static final String STUDENT = "STUDENT";
        public static final String ROLE_PREFIX = "ROLE_";
    }

    public static final class JwtConstants {
        private JwtConstants() {}

        public static final String ROLE_CLAIM = "role";
        public static final String AUTH_HEADER = "Authorization";
        public static final String BEARER_PREFIX = "Bearer ";
        public static final int BEARER_PREFIX_LENGTH = 7;
    }

    public static final class Queries {
        private Queries() {}

        public static final String FIND_STUDENTS_BY_COURSE_ID =
                "SELECT s FROM Student s JOIN s.courses c WHERE c.id = :courseId";
        public static final String FIND_COURSES_BY_TOPIC =
                "SELECT c FROM Course c WHERE c.topics LIKE %:topic%";
        public static final String FIND_COURSES_BY_STUDENT_ID =
                "SELECT c FROM Course c JOIN c.students s WHERE s.id = :studentId";
    }

    public static final class ValidationMessages {
        private ValidationMessages() {}

        public static final String NAME_REQUIRED = "Name is required";
        public static final String DOB_REQUIRED = "Date of birth is required";
        public static final String GENDER_REQUIRED = "Gender is required";
        public static final String STUDENT_CODE_REQUIRED = "Student code is required";
        public static final String COURSE_NAME_REQUIRED = "Course name is required";
        public static final String ADDRESS_LINE_REQUIRED = "Address line is required";
        public static final String CITY_REQUIRED = "City is required";
        public static final String STATE_REQUIRED = "State is required";
        public static final String PINCODE_REQUIRED = "Pincode is required";
        public static final String ADDRESS_TYPE_REQUIRED = "Address type is required (PERMANENT, CORRESPONDENCE, CURRENT)";
        public static final String DOB_FORMAT_REQUIRED = "Date of birth is required (yyyy-MM-dd)";
    }
}