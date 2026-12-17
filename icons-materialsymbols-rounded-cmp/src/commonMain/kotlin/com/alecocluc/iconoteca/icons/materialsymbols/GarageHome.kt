package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GarageHome: ImageVector
    get() {
        if (_GarageHome != null) {
            return _GarageHome!!
        }
        _GarageHome = ImageVector.Builder(
            name = "GarageHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(498.91f, 138f)
                quadTo(507.83f, 141f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 810f)
                quadTo(800f, 822.75f, 791.32f, 831.37f)
                quadTo(782.65f, 840f, 769.82f, 840f)
                quadTo(757f, 840f, 748.5f, 831.37f)
                quadTo(740f, 822.75f, 740f, 810f)
                lineTo(740f, 390f)
                lineTo(480f, 195f)
                lineTo(220f, 390f)
                lineTo(220f, 810f)
                quadTo(220f, 822.75f, 211.32f, 831.37f)
                quadTo(202.65f, 840f, 189.82f, 840f)
                quadTo(177f, 840f, 168.5f, 831.37f)
                quadTo(160f, 822.75f, 160f, 810f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(452.3f, 141f, 461.34f, 138f)
                quadTo(470.39f, 135f, 480.2f, 135f)
                quadTo(490f, 135f, 498.91f, 138f)
                close()
                moveTo(340f, 780f)
                lineTo(620f, 780f)
                lineTo(620f, 670f)
                lineTo(340f, 670f)
                lineTo(340f, 780f)
                close()
                moveTo(340f, 610f)
                lineTo(620f, 610f)
                lineTo(620f, 500f)
                lineTo(340f, 500f)
                lineTo(340f, 610f)
                close()
                moveTo(310f, 840f)
                quadTo(297.25f, 840f, 288.63f, 831.37f)
                quadTo(280f, 822.75f, 280f, 810f)
                lineTo(280f, 470f)
                quadTo(280f, 457.25f, 288.63f, 448.62f)
                quadTo(297.25f, 440f, 310f, 440f)
                lineTo(650f, 440f)
                quadTo(662.75f, 440f, 671.38f, 448.62f)
                quadTo(680f, 457.25f, 680f, 470f)
                lineTo(680f, 810f)
                quadTo(680f, 822.75f, 671.38f, 831.37f)
                quadTo(662.75f, 840f, 650f, 840f)
                lineTo(310f, 840f)
                close()
            }
        }.build()
        return _GarageHome!!
    }

@Suppress("ObjectPropertyName")
private var _GarageHome: ImageVector? = null
