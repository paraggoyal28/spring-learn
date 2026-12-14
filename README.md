# spring-learn
Learning Spring and related frameworks

# Free Spring Resources
* https://javabulletin.substack.com/p/spring-boot-interview-quiz-why-is/
* https://javabulletin.substack.com/p/java-interview-questions

# Complete Java Backend - https://github.com/atharvaM89/Complete_Java_Backend/tree/main
# Complete Java Core - https://github.com/atharvaM89/Complet_Core_Java/tree/main

Maven Lifecycle
validate -> initialize -> compile -> test -> package -> verify -> install -> deploy
If I do mvn verify then from validate all steps are run.
Basically validate, initialize,  compile,  test,  package, verify, install
Install is for this project artifacts to be used by other projects. 
Pushes the artifacts to local ~/.m2 repository
Used in multi project setup
Package is just for building the app and generating the jar file. Used In CICD
Deploy is all install, deploys artifacts to remote ~/.m2 repository

Difference between mvn install and mvn clean install
mvn install: Starts from validate in the default lifecycle, compiles and tests the code, package the 
JAR/WAR, runs verification checks, and copies the artifact into our local ~/.m2/repository.
Does not run clean first, so existing files in target/ stay unless overridden

mvn clean install: Runs the clean lifecycle first (pre-clean, clean, post-clean) to wipe target/
and then run the default lifecycle from validate through install
Earlier failures stop the clean: If compilation fails in compile, a unit test fails in test,
or a check fails in verify: Maven stops right there, and does not reach install.
Local vs. Remote - install updates your local machine's ~/.m2/repository; it does not upload to a remote
repository (that is deploy).

Q. Why constructor injection preferred over setter/field injection

1. **All required dependencies are mandatory upfront**: Because in constructor injection, all fields needs to be present before the actual object is created,
unlike in setter/field injection where the object can be created first and then the dependencies can be injected
So we cannot create a object without all its dependencies resolved.
2. **Circular Dependency Surface Earlier**: In constructor injection, circular dependency exception is thrown at the start of the application.
Unlike setter/field injection, which can sometimes defer wiring (via proxies)

GIT

Resolving conflicts
git add .
git rebase --continue


role authorization in spring security
users             authorities
username          username
password          authority
enabled

authentication

plain {noop}test123 for plain password


@Bean
public UserDetailsManager userDetailManager(DataSource datasource) {
return new JdbcUserDetailsManager(dataSource);
}

using bcrypt for encrypted password

changed the password length to 58
{bcrypt}<hash>

we can define our own custom table and own custom columns
how to query our own custom tables
Provide query to find user by user name
Provide query to find authorities/roles by user name

telling spring security how to access our custom tables


spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password-root

# Turn off the banner
spring.main.banner-mode=off
# Logging level off
logging.level.root=warn