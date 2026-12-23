# Provision your own Jenkins job

Creates one pipeline job that builds this repository's `Jenkinsfile`.
Requires: filled `JENKINS_URL`/`JENKINS_USER`/`JENKINS_TOKEN` (see the access
checklist) and a contour that grants you job creation. A `403` on create means
the contour does not — use your assigned job or ask the operator.

## Steps

1. Save the job XML below as `job.xml`, replacing both `<...>` placeholders.
2. Review it: the XML is the complete job definition — you are creating exactly this.
3. Run `JOB_NAME=<your-job-name> JOB_CONFIG_XML=job.xml sh knowledge/integrations/examples/create-jenkins-job.sh --allow-write`.
4. Verify read-only: `GET $JENKINS_URL/job/<your-job-name>/api/json?tree=name,url` answers 200.
5. Record the job URL (without credentials) in `docs/plans/01-contour-access.md`.

```xml
<?xml version='1.1' encoding='UTF-8'?>
<flow-definition plugin="workflow-job">
  <description>Generated project pipeline</description>
  <definition class="org.jenkinsci.plugins.workflow.cps.CpsScmFlowDefinition" plugin="workflow-cps">
    <scm class="hudson.plugins.git.GitSCM" plugin="git">
      <userRemoteConfigs>
        <hudson.plugins.git.UserRemoteConfig>
          <url>https://&lt;your-git-host&gt;/&lt;group&gt;/&lt;project&gt;.git</url>
        </hudson.plugins.git.UserRemoteConfig>
      </userRemoteConfigs>
      <branches><hudson.plugins.git.BranchSpec><name>*/main</name></hudson.plugins.git.BranchSpec></branches>
    </scm>
    <scriptPath>Jenkinsfile</scriptPath>
  </definition>
</flow-definition>
```

Nested folders need the folder to exist already — creating folder trees is
operator territory. One explicit job, one verification, one evidence line.

