package org.devops.ansible

class Logging {
    static void log(script, String status, String env) {
        script.echo "Deployment to ${env} status: ${status}"
        // Optionally write to a file or database
    }
}
