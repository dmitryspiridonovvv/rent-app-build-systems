plugins { 
    java 
} 
java { 
    toolchain { 
        languageVersion = JavaLanguageVersion.of(21) 
    } 
} 
dependencies { 
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2") 
} 
tasks.test { 
    useJUnitPlatform() 
} 
