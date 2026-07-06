def useWrapper = request.properties.get("useWrapper")

// Accept true/false as well as yes/no, case-insensitively
def shouldRun = useWrapper?.toLowerCase() in ["true", "yes", "y"]

if (shouldRun) {
    def projectDir = new File(request.outputDirectory, artifactId)
    def mvn = System.getProperty("os.name").toLowerCase().contains("win") ? "mvn.cmd" : "mvn"

    def proc = new ProcessBuilder(mvn, "wrapper:wrapper")
            .directory(projectDir)
            .inheritIO()
            .start()

    if (proc.waitFor() != 0) {
        throw new RuntimeException("Post-generate goal failed")
    }
} else {
    println "Skipping goal (useWrapper=${useWrapper})"
}