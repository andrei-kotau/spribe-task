**Info**
Task description is located in task-description.txt

**How To Run Tests**
Open Git-Bash in project's directory and run:
> mvn clean verify

To start Allure server and open reports in browser:
> mvn allure:serve

**Multithreading**  
Tests paralleled by 'classes'. Right now this value is hardcoded
(see `<parallel>classes</parallel>` in surefire configuration) but
can be changed and moved as a separate variable similar to `threadCount`.
Default thread count is set to 3. This value can be changed by
editing `<threadCount>3</threadCount>` in pom.xml. Or via command-line:
> mvn clean verify -DthreadCount=5

**Configuration**  
In 'resources' you can find .json configuration file. One config file per
environment. Filename pattern is following:
> {environment}-test-settings.json

For details go to `SpribeConfiguration` class. Also, there are some comments
in `overrideAnyTestSettingsWithEnvVariables` class.

**Tests Description**

CreatePlayerTest - covers 'create' endpoint  
GetPlayerTest - covers 'get' and 'getAll' endpoints  
UpdatePlayerTest - covers 'update' endpoint

And also I decided to dedicate a separate package 'role' to all
scenarios related to relations between 'user', 'admin' and 'supervisor'.
This package covers 'delete' endpoint tests.

I left only AdminRoleTest without any code because, as per task, it is
enough to write few positive/negative test cases for each controller -
which is already done.

Each test class at the top - contains list with test scenarios, this is
done just for convenience purpose as I didn't have Test Management system
like Jira or TestRail to design test cases (or check-lists) in one place.

For some of the tests I use @DataProvider, and for some of them I intentionally
don't - just to show both approaches in action. For example all negative scenarios
related to 'password' can be shrunk into single @DataProvider test.

**TODOs And Things To Improve**  
* Running tests from intellij will show all logs. But as far as I understand 
  Allure Report does not automatically capture Log4j logs. So need to implement 
  AllureLogger or TestNG AllureListener to capture logs (or find possible 
  ready-to-go solutions/libraries online)
* Add more logs in the framework: when test starts, when api called, when test ends,
  description for each step/factory/mapper method etc.
* Use Allure features to add more information to the report. Add
  Allure annotations like @Description, @Epic, @Feature etc
* Cover more scenarios with automation

**Bugs/Issues Found:**

**Important**:  
/player/create/ endpoint:

* it is possible to set any gender (not only male or female)
* it is possible to create 2 users with same 'screen name'

Requirements says that ‘password’ must contain latin letters
AND numbers (min 7 max 15 characters), but:

* it is possible to create password with numbers ONLY
* it is possible to create password with latin letters ONLY
* it is possible to create password with non-latin letters
* it is possible to create password with <7 letters
* it is possible to create password with >15 letters

/player/update/ endpoint:

* it is possible to update user age with negative value (-1 for example)
* it is possible to update user age with value < 16
* it is possible to update user age with value > 60
* supervisor cannot change user's role to 'admin' and admin's role to 'user'
* PLUS - all issues related to 'gender' and 'password' that exist
  in /player/create endpoint and described above

/player/get/all endpoint:

* returns only last 10 players
* doesn't return 'role' field for players in response, 'role'
  should be returned according to swagger. 'login' also absent, but
  it is not mentioned in swagger. And also I see 'password' field is
  missing in many responses, though this might be expected due to
  security reasons.

/player/get endpoint:

* it is possible to call /player/get without authorization. Any
  user can get info about any other player/admin by id. 'editor' can
  be added in query parameter to fix that.

/player/delete endpoint:

* player with 'user' role can delete any other 'user' or 'admin'
* player with 'user' role can delete himself

**Medium and Minor Issues:**

* /player/create/ endpoint uses GET method, when it is better to use POST
* password - in /player/create/ endpoint is optional in swagger,
  better to change it to mandatory
* Admin can delete himself (requirements say that 'Users' cannot delete
  themselves but not sure about Admins)
* when user tries to create another user or admin - server
  returns 403. when user tries to create supervisor - server returns 400.
  Feels like it should be 403 as well.
* when player doesn't exist in database /player/get returns 200 ok with
  empty player fields inside. 404 status code could be more convenient
* 400 errors on creating/updating players don't show any meaningful message,
  to understand what went wrong
* lots of fields in /player/create response object returned as null, if
  we don't show them for security reason - that's
  fine, otherwise - worth fixing. Response example:
  `    {
      "id": 1084848507,
        "login": "login-auto-J2CX6i",
        "password": null,
        "screenName": null,
        "gender": null,
        "age": null,
        "role": null
      }`