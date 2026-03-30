# 0.4
###### 2026-03-30

- Pull request #39: IREP-609 - added validation messages
- Pull request #35: MTS-29546 fixed high severity snyk issues
- Pull request #33: IREP-732 - hiding CiamSession from Swagger UI
- Pull request #30: [NO JIRA] Minor cleanup for validation
- Pull request #31: [NO JIRA] Removing OK Client
- Pull request #14: [NO JIRA] further compartmentalization of oauth beans
- Pull request #28: [NO JIRA] Adding test json loader util

# 0.3
###### 2026-01-07

- Pull request #24: IREP-223 - added Swagger UI feature
- Pull request #21: IREP-225 - added RedisHolder to school-test
- Pull request #22: IREP-224 - CORS configuration
- IREP-590 - 3rd bullet for reactor inheritance
- Pull request #17: Update school-parent pom to inherit from school-reactor - this prevents repeating the distributionManagement, repositories, and pluginRepositories, as well as cengage-parent Merge in MTSBOOT/school-boot from school-parent-update to release/0.2 Squashed commit of the following: commit 63075cab482661b108c26f52f9d63e757b1fd466 Author: David Hall <david.hall@cengage.com> Date: Tue Dec 16 11:12:30 2025 -0500 Update school-parent pom to inherit from school-reactor - this prevents repeating the distributionManagement, repositories, and pluginRepositories, as well as cengage-parent
- IREP-590 - updated versions; added argLine

# 0.2
###### 2025-12-16

- Pull request #16: [NO JIRA] Reorganize POMs; add parent pom; rename module aggregation to reactor
- Pull request #8: Adding an opinion for feign configuration URLs
- Pull request #12: MTS-27479 default feign httpclient does not support PATCH requests.
- Pull request #10: IREP-343 - wrong session artifact ID in BOM

# 0.1
###### 2025-09-10

- Pull request #9: IREP-222 - opinionated configuration
- [NO JIRA] Support true optionality of spring oauth dependencies by splitting the truly optional/conditional bean into a separate configuration class
- IREP-207 - adding additional conditional logic
- IREP-207 changed logic on bean creation
- IREP-207 updated README with required bean and switched back SchoolFeignConfig to its working version
