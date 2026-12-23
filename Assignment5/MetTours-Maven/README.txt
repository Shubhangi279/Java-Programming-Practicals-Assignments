MetTours Maven project

Requirements:
- JDK 17 or newer
- Apache Maven

Run from this project folder:
    mvn clean compile
    mvn exec:java -Dexec.mainClass=metours.TourTest

If the exec:java command says the plugin is unavailable, add this inside pom.xml, before </project>:
<build>
  <plugins>
    <plugin>
      <groupId>org.codehaus.mojo</groupId>
      <artifactId>exec-maven-plugin</artifactId>
      <version>3.5.0</version>
    </plugin>
  </plugins>
</build>

Notes:
- The uploaded PremiumTours.java was incomplete, so the senior/women calculations were completed consistently with the visible code.
- The uploaded code was ambiguous about the luxury-tax annotation target. This version applies the annotation to classes, matching the class.getAnnotation(...) lookup.
- Adjust the assumed discounts if your assignment statement specifies different rules.
