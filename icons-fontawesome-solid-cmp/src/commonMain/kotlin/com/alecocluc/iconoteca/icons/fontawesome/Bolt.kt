package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bolt: ImageVector
    get() {
        if (_Bolt != null) {
            return _Bolt!!
        }
        _Bolt = ImageVector.Builder(
            name = "Bolt",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(338.8f, -9.9f)
                curveToRelative(11.9f, 8.6f, 16.3f, 24.2f, 10.9f, 37.8f)
                lineTo(271.3f, 224f)
                lineTo(416f, 224f)
                curveToRelative(13.5f, 0f, 25.5f, 8.4f, 30.1f, 21.1f)
                reflectiveCurveToRelative(0.7f, 26.9f, -9.6f, 35.5f)
                lineToRelative(-288f, 240f)
                curveToRelative(-11.3f, 9.4f, -27.4f, 9.9f, -39.3f, 1.3f)
                reflectiveCurveToRelative(-16.3f, -24.2f, -10.9f, -37.8f)
                lineTo(176.7f, 288f)
                lineTo(32f, 288f)
                curveToRelative(-13.5f, 0f, -25.5f, -8.4f, -30.1f, -21.1f)
                reflectiveCurveToRelative(-0.7f, -26.9f, 9.6f, -35.5f)
                lineToRelative(288f, -240f)
                curveToRelative(11.3f, -9.4f, 27.4f, -9.9f, 39.3f, -1.3f)
                close()
            }
        }.build()
        return _Bolt!!
    }

@Suppress("ObjectPropertyName")
private var _Bolt: ImageVector? = null
