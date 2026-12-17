package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Propane: ImageVector
    get() {
        if (_Propane != null) {
            return _Propane!!
        }
        _Propane = ImageVector.Builder(
            name = "Propane",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 240f)
                lineTo(570f, 240f)
                lineTo(570f, 190f)
                lineTo(390f, 190f)
                lineTo(390f, 240f)
                close()
                moveTo(340f, 720f)
                lineTo(340f, 810f)
                quadTo(340f, 822.75f, 331.32f, 831.37f)
                quadTo(322.65f, 840f, 309.82f, 840f)
                quadTo(297f, 840f, 288.5f, 831.37f)
                quadTo(280f, 822.75f, 280f, 810f)
                lineTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 180f)
                quadTo(320f, 156f, 338f, 138f)
                quadTo(356f, 120f, 380f, 120f)
                lineTo(580f, 120f)
                quadTo(604f, 120f, 622f, 138f)
                quadTo(640f, 156f, 640f, 180f)
                lineTo(640f, 240f)
                lineTo(680f, 240f)
                quadTo(780f, 240f, 850f, 310f)
                quadTo(920f, 380f, 920f, 480f)
                quadTo(920f, 580f, 850f, 650f)
                quadTo(780f, 720f, 680f, 720f)
                lineTo(680f, 810f)
                quadTo(680f, 822.75f, 671.32f, 831.37f)
                quadTo(662.65f, 840f, 649.82f, 840f)
                quadTo(637f, 840f, 628.5f, 831.37f)
                quadTo(620f, 822.75f, 620f, 810f)
                lineTo(620f, 720f)
                lineTo(340f, 720f)
                close()
            }
        }.build()
        return _Propane!!
    }

@Suppress("ObjectPropertyName")
private var _Propane: ImageVector? = null
