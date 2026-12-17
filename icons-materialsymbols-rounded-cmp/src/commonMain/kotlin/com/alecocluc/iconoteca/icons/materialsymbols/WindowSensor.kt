package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WindowSensor: ImageVector
    get() {
        if (_WindowSensor != null) {
            return _WindowSensor!!
        }
        _WindowSensor = ImageVector.Builder(
            name = "WindowSensor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(889.82f, 340f)
                quadTo(877f, 340f, 868.5f, 331.37f)
                quadTo(860f, 322.75f, 860f, 310f)
                lineTo(860f, 150f)
                quadTo(860f, 137.25f, 868.68f, 128.62f)
                quadTo(877.35f, 120f, 890.18f, 120f)
                quadTo(903f, 120f, 911.5f, 128.62f)
                quadTo(920f, 137.25f, 920f, 150f)
                lineTo(920f, 310f)
                quadTo(920f, 322.75f, 911.32f, 331.37f)
                quadTo(902.65f, 340f, 889.82f, 340f)
                close()
                moveTo(120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(700f, 120f)
                quadTo(724.75f, 120f, 742.38f, 137.62f)
                quadTo(760f, 155.25f, 760f, 180f)
                lineTo(760f, 780f)
                quadTo(760f, 804.75f, 742.38f, 822.37f)
                quadTo(724.75f, 840f, 700f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                close()
                moveTo(180f, 450f)
                lineTo(400f, 450f)
                lineTo(400f, 425f)
                quadTo(400f, 419f, 404.5f, 414.5f)
                quadTo(409f, 410f, 415f, 410f)
                lineTo(465f, 410f)
                quadTo(471f, 410f, 475.5f, 414.5f)
                quadTo(480f, 419f, 480f, 425f)
                lineTo(480f, 450f)
                lineTo(700f, 450f)
                lineTo(700f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 450f)
                close()
                moveTo(180f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(700f, 780f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _WindowSensor!!
    }

@Suppress("ObjectPropertyName")
private var _WindowSensor: ImageVector? = null
