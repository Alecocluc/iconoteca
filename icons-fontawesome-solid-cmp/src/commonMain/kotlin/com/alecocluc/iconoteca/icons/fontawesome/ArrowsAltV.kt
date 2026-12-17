package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowsAltV: ImageVector
    get() {
        if (_ArrowsAltV != null) {
            return _ArrowsAltV!!
        }
        _ArrowsAltV = ImageVector.Builder(
            name = "ArrowsAltV",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(406.6f, 502.6f)
                lineToRelative(96f, -96f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(492.9f, 352f, 480f, 352f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 320f)
                lineToRelative(-64f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                reflectiveCurveToRelative(-2.2f, 25.7f, 6.9f, 34.9f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                close()
                moveTo(150.6f, 9.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-9.2f, 9.2f, -11.9f, 22.9f, -6.9f, 34.9f)
                reflectiveCurveTo(19.1f, 160f, 32f, 160f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -320f)
                lineToRelative(64f, 0f)
                curveToRelative(12.9f, 0f, 24.6f, -7.8f, 29.6f, -19.8f)
                reflectiveCurveToRelative(2.2f, -25.7f, -6.9f, -34.9f)
                lineToRelative(-96f, -96f)
                close()
            }
        }.build()
        return _ArrowsAltV!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsAltV: ImageVector? = null
