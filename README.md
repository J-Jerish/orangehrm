
# OrangeHRM - Selenium Java (POM + TestNG)

## Run
```
mvn -q clean test
```
Headless:
```
mvn -q clean test -Dheadless=true
```

## Tests
- Valid login -> Dashboard
- Invalid login -> "Invalid credentials"
- Empty credentials -> "Required" validations

## Config
Edit `src/main/resources/config.properties` or override with VM args, e.g.
```
-Dheadless=true -DexplicitWaitSec=15
```
