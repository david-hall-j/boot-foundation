banzaiMavenPipeline {

  artifactStore = "ARTIFACTORY"

  workflow = [
    type: 'cd'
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