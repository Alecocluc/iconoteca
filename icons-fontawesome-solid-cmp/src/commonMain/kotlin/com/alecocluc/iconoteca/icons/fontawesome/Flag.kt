package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Flag: ImageVector
    get() {
        if (_Flag != null) {
            return _Flag!!
        }
        _Flag = ImageVector.Builder(
            name = "Flag",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(64f, 14.3f, 49.7f, 0f, 32f, 0f)
                reflectiveCurveTo(0f, 14.3f, 0f, 32f)
                lineTo(0f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -121.6f)
                lineToRelative(62.7f, -18.8f)
                curveToRelative(41.9f, -12.6f, 87.1f, -8.7f, 126.2f, 10.9f)
                curveToRelative(42.7f, 21.4f, 92.5f, 24f, 137.2f, 7.2f)
                lineToRelative(37.1f, -13.9f)
                curveToRelative(12.5f, -4.7f, 20.8f, -16.6f, 20.8f, -30f)
                lineToRelative(0f, -247.7f)
                curveToRelative(0f, -23f, -24.2f, -38f, -44.8f, -27.7f)
                lineToRelative(-11.8f, 5.9f)
                curveToRelative(-44.9f, 22.5f, -97.8f, 22.5f, -142.8f, 0f)
                curveToRelative(-36.4f, -18.2f, -78.3f, -21.8f, -117.2f, -10.1f)
                lineTo(64f, 54.4f)
                lineTo(64f, 32f)
                close()
            }
        }.build()
        return _Flag!!
    }

@Suppress("ObjectPropertyName")
private var _Flag: ImageVector? = null
