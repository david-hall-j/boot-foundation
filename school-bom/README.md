# School Boot Bill-of-Materials (BOM)

Add the following to the `dependencyManagement` section of your `pom.xml` to use the School Boot BOM:

```xml
<dependency>
    <groupId>com.cengage.mindtapschool.boot</groupId>
    <artifactId>school-bom</artifactId>
    <version>${school.boot.version}</version>
    <type>pom</type>
    <scope>import</scope>
</dependency>
```