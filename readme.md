* Authentication (try to get 403 for some endpoints)
* Плохие респонс коды в апи-сообщениях
* player/get/all не возвращает role
* as tests can run in prod, it is good to cleanup all users created during the test
* I don't see any restrictions in requirements so in my tests Admin can
* Delete Self, but not sure whether this is expected behavior
TODO:
* add data-provider for some negative test-cases to show possible options for testing
* add more logs: test starts, test ends, description for each steps/factory/mapper method etc

High:
/player/create/ endpoint:
* it is possible to set any gender (not only male or female)
* it is possible to create 2 users with same screen name
  Requirements says that ‘password’ must contain latin letters AND numbers  (min 7 max 15 characters), but:
* it is possible to create password with numbers ONLY
* it is possible to create password with numbers ONLY
* it is possible to create password with non-latin letters
* it is possible to create password with <7 letters
* it is possible to create password with >15 letters

/player/update/{editor}/{id} endpoint:
* it is possible to update user age with negative value (-1 for example)
* it is possible to update user age with value < 16
* it is possible to update user age with value > 60
* supervisor cannot change user's role to 'admin' and admin's role to 'user'
* all issues related to gender and password that exist in /player/create endpoint

/player/get/all endpoint:
* doesn't return 'role' field for players in response, 'role' should be returned according to swagger. 'login' also absent, but it is not mentioned in swagger. And also I see 'password' field is missing from many responses, this might be done because of security reasons.

Role-management:

Medium:
* /player/create/ endpoint uses GET method, when it is better to use POST
* password - in /player/create/ endpoint is optional in swagger, better to change it to mandatory
* it is possible to call /player/get without authorization. Any user can get info about any person by id. 'editor' can
  be added in query parameter to fix that

Minor:

* it is not possible to /player/create/ a user twice with the same login, but if you submit user with the same login -
  it returns 200 ok with the response of already created user. Most likely better to return 400(bad request) or 409(
  conflict) in this scenario
* lots of fields in /player/create response object returned as null, if we don't show them for security reason - that's
  fine
  {
  "id": 1084848507,
  "login": "login-auto-J2CX6i",
  "password": null,
  "screenName": null,
  "gender": null,
  "age": null,
  "role": null
  }
* when user tries to create another user or admin - server returns 403. when user tries to create supervisor - server returns 400. Feels like it should be 403 as well.
* when player doesn't exist in database /player/get returns 200 ok with empty player fields inside. 404 status code could be more convenient
* 400 errors on creating/updating players doesn't show any meaningful message, to understand what went wrong

List of test scenarios in each of test .java file is added only for convenience, as we don't have Test Management system
like Jira Zephyr or TestRail or anything similar to store test cases. These lists can be deleted in the future
especially assuming that IntelliJ's 'Structure' window is capable of showing all tests/methods inside a class.