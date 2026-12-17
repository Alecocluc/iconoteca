package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Propane: ImageVector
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
                moveTo(280f, 660f)
                lineTo(680f, 660f)
                quadTo(755f, 660f, 807.5f, 607.5f)
                quadTo(860f, 555f, 860f, 480f)
                quadTo(860f, 405f, 807.5f, 352.5f)
                quadTo(755f, 300f, 680f, 300f)
                lineTo(280f, 300f)
                quadTo(205f, 300f, 152.5f, 352.5f)
                quadTo(100f, 405f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(390f, 240f)
                lineTo(570f, 240f)
                lineTo(570f, 190f)
                lineTo(390f, 190f)
                lineTo(390f, 240f)
                close()
                moveTo(340f, 720f)
                lineTo(340f, 810f)
                quadTo(340f, 823f, 331.5f, 831.5f)
                quadTo(323f, 840f, 310f, 840f)
                quadTo(297f, 840f, 288.5f, 831.5f)
                quadTo(280f, 823f, 280f, 810f)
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
                quadTo(680f, 823f, 671.5f, 831.5f)
                quadTo(663f, 840f, 650f, 840f)
                quadTo(637f, 840f, 628.5f, 831.5f)
                quadTo(620f, 823f, 620f, 810f)
                lineTo(620f, 720f)
                lineTo(340f, 720f)
                close()
            }
        }.build()
        return _Propane!!
    }

@Suppress("ObjectPropertyName")
private var _Propane: ImageVector? = null
