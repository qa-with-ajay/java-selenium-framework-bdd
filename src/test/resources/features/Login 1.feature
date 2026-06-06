Feature: Login 1

  @DataClass=TestData
  @DataFile=TestData.xml
  @XmlRootTag=dataset
  @RunDataDrivenTestWithDataInjection
  Scenario: Implement data driven testing f1sc1
    Given user print data from data driven using data injection

  @RunDataDrivenTestWithScenarioOutline
  Scenario Outline: Implement data driven testing f1sc2 <index>
    And user print data from data driven using scenario outline for <index>
    Examples:
      | index |
      | 1     |
      | 2     |

