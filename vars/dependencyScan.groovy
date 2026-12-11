
// Function used for checking the project dependencies

def call(Map config = [:]) {

    def projectName = config.name ?: 'Application'
    def scanPath = config.scanPath ?: '.'
    def reportDir = config.reportDir ?: 'dependency-check-report'

    // Exclude files or directories from scanning
    def scanExcludes = config.scanExcludes ?: []

    def excludeArguments = scanExcludes.collect {
        "--exclude '${it}'"
    }.join('\n')

    // Create report directory
    sh """
        mkdir -p '${reportDir}'
    """

    // Run OWASP Dependency-Check
    dependencyCheck(
        nvdCredentialsId: 'nvd-api-key',
        additionalArguments: """
            --project "${projectName}"
            --scan "${scanPath}"
            --out "${reportDir}"
            --format XML
            --format HTML
            --prettyPrint
            --disableYarnAudit
            ${excludeArguments}
        """,
        odcInstallation: 'OWASP-Dependency-Check'
    )

    // Publish vulnerability results
    dependencyCheckPublisher(
        pattern: "${reportDir}/dependency-check-report.xml",
        // failedTotalCritical: 0,
        // failedTotalHigh: 0,
        stopBuild: false
    )

    // Archive reports (optional)
    // archiveArtifacts(
    //     artifacts: "${reportDir}/*",
    //     allowEmptyArchive: false
    // )

    echo 'Dependency-Check completed!'
}
