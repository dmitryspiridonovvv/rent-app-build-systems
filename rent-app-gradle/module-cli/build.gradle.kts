plugins { 
    application 
} 
java { 
    toolchain { 
        languageVersion = JavaLanguageVersion.of(21) 
    } 
} 
dependencies { 
    implementation(project(":module-core")) 
    implementation("org.fusesource.jansi:jansi:2.4.2") 
} 
application { 
    mainClass = "by.gstu.project.cli.Main" 
} 
