import org.devops.ansible.Deploy
import org.devops.ansible.Approval

def call(Map config) {

    stage('Manual Approval') {
        Approval.request(this, config.env)
    }

    stage("Deploy to ${config.env}") {
        Deploy.run(this, config.playbook, config.inventory, config.env)
    }
}
