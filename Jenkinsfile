banzaiMavenPipeline {

  artifactStore = "ARTIFACTORY"

  workflow = [
    type: 'cd'
  ]

  slack = [
          notify: '#mts-ash-build-notification'
  ]

  java = [
      version: 21
  ]

  onFailure = 'preserve'

  timeout = 120

  sonar = [
       failQualityGateLevel : 'NONE'
  ]

}