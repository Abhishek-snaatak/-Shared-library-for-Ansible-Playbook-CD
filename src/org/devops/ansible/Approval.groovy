package org.devops.ansible

class Approval {
    static void request(script, String env) {
        if(env == 'prod') {
            script.input message: "Approve deployment to ${env}?", ok: 'Deploy'
        }
    }
}
