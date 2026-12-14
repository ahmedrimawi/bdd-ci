Feature: Sign in

  Scenario Outline: Sign in as <username> with a <case> password
    Given I open the login page
    When I sign in with "<username>" and "<password>"
    Then the message should be "<message>"

    Examples:
      | username | case    | password | message             |
      | demo     | valid   | practice | Welcome, demo       |
      | demo     | invalid | wrong    | Invalid credentials |
