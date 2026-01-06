banzaiMavenPipeline {
  agent = 'al2023-docker'

  artifactStore = "ARTIFACTORY"

  java = [
      version: 21
  ]

  onFailure = 'preserve'

  timeout = 120

  sonar = [
       failQualityGateLevel : 'NONE'
  ]

}
