plugins {
    java
    application
}

group = "com.MiguelCampos.tema4gradle"
version = "1.0-SNAPSHOT"

application {

    mainClass.set("com.campos.tema4gradle.Main")
}

repositories {
    mavenCentral()
}

dependencies {

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")


    implementation(platform("dev.langchain4j:langchain4j-bom:1.10.0"))
    implementation("dev.langchain4j:langchain4j-open-ai")
}



tasks.register<Exec>("ollamaVersion") {
    group = "ollama"
    // Usamos powershell porque estamos en Windows
    commandLine("powershell", "-NoProfile", "-Command", "ollama --version")
}

tasks.register<Exec>("ollamaPs") {
    group = "ollama"
    commandLine("powershell", "-NoProfile", "-Command", "ollama ps")
}

tasks.register("llmInfo") {
    group = "ollama"
    description = "Ejecuta comandos de Ollama y muestra info"
    dependsOn("ollamaVersion", "ollamaPs")
    doLast {
        println("Demo finalizada con éxito en Windows")
    }
}

tasks.test {
    useJUnitPlatform()
}