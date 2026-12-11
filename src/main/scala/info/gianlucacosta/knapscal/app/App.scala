package info.gianlucacosta.knapscal.app

import info.gianlucacosta.helios.fx.app.{AppBase, AppInfo, AppMain, SplashStage}
import javafx.stage.Stage
import info.gianlucacosta.knapscal.AppInfo
import scalafx.application.Platform


object App extends AppMain[App](classOf[App])

class App extends AppBase(AppInfo) {
  override def startup(appInfo: AppInfo, splashStage: SplashStage, primaryStage: Stage): Unit = {
    val mainScene = new MainScene(appInfo)

    Platform.runLater {
      primaryStage.setScene(mainScene)
    }

    Platform.runLater {
      primaryStage.sizeToScene()
    }

    Platform.runLater {
      primaryStage.show()

      primaryStage.centerOnScreen()
    }
  }
}
