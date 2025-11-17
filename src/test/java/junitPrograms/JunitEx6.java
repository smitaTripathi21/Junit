package junitPrograms;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

@RunWith(Parameterized.class)
public class JunitEx6 {
    String user;
    String pwd;
    JunitEx7 j;

    public JunitEx6(String user, String pwd) {
        this.user = user;
        this.pwd = pwd;
    }

    @Before
    public void initialize() {
        j = new JunitEx7();
    }

    @Test
    public void login() {
        String users = j.logins(user, pwd);
        System.out.print(users.split("-")[0] + " ");
        System.out.print(users.split("-")[1] + " ");
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
            {"user1", "123"},
            {"user2", "123"},
            {"user3", "123"},
        };
    }
}