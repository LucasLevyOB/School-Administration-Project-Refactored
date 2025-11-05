package pkgfinal;

import javax.swing.JFrame;

public class ScreenFactory {

    public JFrame create(ScreenType type) {
        switch (type) {
            case ADMIN_LOGIN:
                return new AdminLogin();
            case ADMIN_HOME:
                return new AdminHomePage();
            case TEACHER_HOME:
                return new TeacherHome();
            case STUDENT_HOME:
                return new StudentHome();
            case INSTALLMENTS:
                return new Installments();
            case FEES_1:
                return new Fees1();
            case FEES_2:
                return new Fees2();
            case FEES_3:
                return new Fees3();
            case FEES_4:
                return new Fees4();
            case STUDENT_RECORDS:
                return new StudentRecords();
            case TEACHER_RECORDS:
                return new TeacherRecords();
            case NEW_STUDENT:
                return new NewStudent();
            case NEW_TEACHER:
                return new NewTeacher();
            case ADMIN_SIGN_UP:
                return new AdminSignUp();
            case CHANGE_ADMIN_PASS:
                return new ChangeAdminPass();
            case FORGOT_PASSWORD:
                return new ForgotPass();
            case INITIAL:
                return new Initial();
            case ANNUAL_FEES:
                return new annual();
            default:
                throw new IllegalArgumentException("Tipo de tela não suportado: " + type);
        }
    }
}
