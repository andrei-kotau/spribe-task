package org.akotau.tests.role;

import org.akotau.enums.Role;
import org.akotau.tests.BaseTest;
import org.testng.annotations.DataProvider;

public class BaseRoleTest extends BaseTest {

    @DataProvider(name = "allRolesDataProvider")
    public Object[][] allRolesDataProvider() {
        return new Object[][]{
                {Role.user},
                {Role.admin},
                {Role.supervisor}
        };
    }

    @DataProvider(name = "userAndAdminDataProvider")
    public Object[][] userAndAdminDataProvider() {
        return new Object[][]{
                {Role.user},
                {Role.admin}
        };
    }
}
