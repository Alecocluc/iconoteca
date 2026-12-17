package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PumpSoap: ImageVector
    get() {
        if (_PumpSoap != null) {
            return _PumpSoap!!
        }
        _PumpSoap = ImageVector.Builder(
            name = "PumpSoap",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -24f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveTo(309.3f, 8f, 296f, 8f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                curveTo(110.3f, -32f, 96f, -17.7f, 96f, 0f)
                close()
                moveTo(64f, 128f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(192f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 128f)
                close()
                moveTo(224f, 344f)
                curveToRelative(0f, 35.3f, -28.7f, 56f, -64f, 56f)
                reflectiveCurveToRelative(-64f, -20.7f, -64f, -56f)
                curveToRelative(0f, -32.5f, 37f, -80.9f, 50.9f, -97.9f)
                curveToRelative(3.2f, -3.9f, 8.1f, -6.1f, 13.1f, -6.1f)
                reflectiveCurveToRelative(9.9f, 2.2f, 13.1f, 6.1f)
                curveTo(187f, 263.1f, 224f, 311.5f, 224f, 344f)
                close()
            }
        }.build()
        return _PumpSoap!!
    }

@Suppress("ObjectPropertyName")
private var _PumpSoap: ImageVector? = null
