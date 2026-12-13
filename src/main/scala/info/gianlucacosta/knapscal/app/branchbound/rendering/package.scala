package info.gianlucacosta.knapscal.app.branchbound

import info.gianlucacosta.eighthbridge.Graph
import info.gianlucacosta.eighthbridge.fx.DefaultStyles
import info.gianlucacosta.knapscal.app.App

package object rendering {
  type KnapScalGraph =
    Graph[KnapScalVertex, KnapScalArc]

  val Stylesheets: List[String] = List(
    DefaultStyles.resourceUrl.toExternalForm,
    App.getResource("KnapScal.css").toExternalForm
  )
}
