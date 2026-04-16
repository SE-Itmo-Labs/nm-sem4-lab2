plugins {
    id("java")
    id("war") // Добавляем для деплоя на servlet-контейнер
}

group = "com.ssnagin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Testing
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // JAX-RS API
    compileOnly("jakarta.ws.rs:jakarta.ws.rs-api:3.1.0")
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")

    // Jackson
    implementation("com.fasterxml.jackson.jakarta.rs:jackson-jakarta-rs-json-provider:2.15.2")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")

    compileOnly("org.projectlombok:lombok:1.18.44")
    annotationProcessor("org.projectlombok:lombok:1.18.44")

    testCompileOnly("org.projectlombok:lombok:1.18.44")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.44")

//    testImplementation("org.glassfish.jersey.containers:jersey-container-servlet:3.1.3")
//    testImplementation("org.glassfish.jersey.inject:jersey-hk2:3.1.3")
//    testImplementation("org.eclipse.jetty:jetty-server:11.0.15")
//    testImplementation("org.eclipse.jetty:jetty-servlet:11.0.15")
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    sourceCompatibility = "17"
    targetCompatibility = "17"
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.war {
    webAppDirectory = file("src/main/resources/webapp")
    archiveVersion.set("")
    archiveFileName.set("lab5.war")
}
