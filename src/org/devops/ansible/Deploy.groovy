package org.devops.ansible

class Deploy {
    static void run(script, String playbook, String inventory, String env) {
        try {
            script.sh """
            ansible-playbook -i ${inventory} ${playbook} \
            -e "env=${env}" \
            --diff
            """
            Logging.log(script, "SUCCESS", env)
        } catch(Exception e) {
            Logging.log(script, "FAILURE", env)
            script.error("Deployment to ${env} failed: ${e.getMessage()}")
        }
    }
}
